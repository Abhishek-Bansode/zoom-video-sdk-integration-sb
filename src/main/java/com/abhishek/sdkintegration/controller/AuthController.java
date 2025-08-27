package com.abhishek.sdkintegration.controller;


import java.util.Map;

import com.abhishek.sdkintegration.dto.AuthRequest;
import com.abhishek.sdkintegration.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Validated
@RequestMapping("/api/v1/zoom")
public class AuthController {

    private static final int EXP_SEC = 7200;
    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/auth")
    public ResponseEntity<?> getSignature(@Valid @RequestBody AuthRequest req) {
        // Build payload and determine expiration
        int expSec;
        if (req.getExpirationSeconds() != null) {
            expSec = req.getExpirationSeconds();
        } else {
            expSec = EXP_SEC;
        }

        String token = jwtService.generateToken(jwtService.buildPayload(req), expSec);
        return ResponseEntity.ok(Map.of("signature", token));
    }


}

