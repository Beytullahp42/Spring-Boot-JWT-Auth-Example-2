package com.beytullahp.web_example.auth.controller;

import com.beytullahp.web_example.auth.dto.LoginRequest;
import com.beytullahp.web_example.auth.dto.RegisterRequest;
import com.beytullahp.web_example.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);

        String token = authService.login(new LoginRequest(request.getUsername(), request.getPassword()));
        return ResponseEntity.ok(Map.of("message", "User added successfully!", "token", token));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@Valid @RequestBody LoginRequest request) {
        String token = authService.login(request);

        return ResponseEntity.ok(Map.of("token", token));
    }
}
