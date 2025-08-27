package com.abhishek.sdkintegration.dto;


import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class AuthRequest {
    @NotNull
    @Min(0)
    @Max(1)
    private Integer role;

    @NotBlank
    @Size(max = 200)
    private String sessionName;

    @Min(1800)
    @Max(172800)
    private Integer expirationSeconds;

    @Size(max = 35)
    private String userIdentity;

    @Size(max = 36)
    private String sessionKey;

    private List<@Pattern(regexp = "AU|BR|CA|CN|DE|HK|IN|JP|MX|NL|SG|US") String> geoRegions;

    @Min(0)
    @Max(1)
    private Integer cloudRecordingOption;

    @Min(0)
    @Max(1)
    private Integer cloudRecordingElection;

    @Min(0)
    @Max(1)
    private Integer videoWebRtcMode;

    // Deprecated, mapped to audioWebRtcMode if present
    @Min(0)
    @Max(1)
    private Integer audioCompatibleMode;

    @Min(0)
    @Max(1)
    private Integer audioWebRtcMode;

    private String telemetryTrackingId;

}


