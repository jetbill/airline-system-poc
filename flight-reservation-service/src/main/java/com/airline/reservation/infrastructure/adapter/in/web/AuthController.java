package com.airline.reservation.infrastructure.adapter.in.web;

import com.airline.reservation.infrastructure.config.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;

    @GetMapping("/token")
    public String getTestToken() {
        // Generamos un token de prueba con rol USER
        return jwtService.generateToken("test-user", "USER");
    }
}
