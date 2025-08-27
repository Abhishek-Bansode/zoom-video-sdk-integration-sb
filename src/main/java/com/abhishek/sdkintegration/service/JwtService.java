package com.abhishek.sdkintegration.service;


import javax.crypto.SecretKey;

import com.abhishek.sdkintegration.dto.AuthRequest;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    private static final int SECONDS_TO_ADD = 7200;
    @Value("${zoom.videosdk.key}")
    private String sdkKey;

    @Value("${zoom.videosdk.secret}")
    private String sdkSecret;

    public String generateToken(Map<String, Object> payload, int expirationSeconds) {
        Instant now = Instant.now();
        Instant expTime;
        if (expirationSeconds > 0) {
            expTime = now.plusSeconds(expirationSeconds);
        } else {
            expTime = now.plusSeconds(SECONDS_TO_ADD);
        }

        byte[] secretBytes = sdkSecret.getBytes(StandardCharsets.UTF_8);
        SecretKey signingKey = Keys.hmacShaKeyFor(secretBytes);

        return Jwts.builder()
                .claims(payload)
                .issuedAt(Date.from(now))
                .expiration(Date.from(expTime))
                .signWith(signingKey)
                .compact();
    }

    public Map<String, Object> buildPayload(AuthRequest req) {
        // Flatten geoRegions to comma-separated string if present
        String geo;
        if (req.getGeoRegions() != null) {
            geo = String.join(",", req.getGeoRegions());
        } else {
            geo = null;
        }

        // audioWebRtcMode preference: explicit over deprecated
        Integer audioMode;
        if (req.getAudioWebRtcMode() != null) {
            audioMode = req.getAudioWebRtcMode();
        } else {
            audioMode = req.getAudioCompatibleMode();
        }

        Map<String, Object> claims = new HashMap<>();

        claims.put("app_key", sdkKey);
        claims.put("role_type", req.getRole());
        claims.put("tpc", req.getSessionName());
        claims.put("version", 1);
        claims.put("user_identity", req.getUserIdentity());
        claims.put("session_key", req.getSessionKey());
        claims.put("geo_regions", geo);
        claims.put("cloud_recording_option", req.getCloudRecordingOption());
        claims.put("cloud_recording_election", req.getCloudRecordingElection());
        claims.put("telemetry_tracking_id", req.getTelemetryTrackingId());
        claims.put("video_webrtc_mode", req.getVideoWebRtcMode());

        return claims;
    }
}
