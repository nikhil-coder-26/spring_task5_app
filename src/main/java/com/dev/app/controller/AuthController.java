package com.dev.app.controller;

import com.dev.app.model.AuthRequest;
import com.dev.app.model.AuthResponse;
import com.dev.app.service.JwtService;
import com.dev.app.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        if (userService.validateUser(request.getUsername(), request.getPassword())) {
            String token = jwtService.generateToken(request.getUsername());
            String refreshToken = jwtService.generateRefreshToken(request.getUsername());
            return ResponseEntity.ok(new AuthResponse(token, refreshToken));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestBody String refreshToken) {
        try {
            String username = jwtService.extractUsername(refreshToken);
            String newToken = jwtService.generateToken(username);
            return ResponseEntity.ok(new AuthResponse(newToken, refreshToken));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
