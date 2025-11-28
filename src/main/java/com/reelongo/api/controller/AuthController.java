package com.reelongo.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");

        // Basic demo validation
        if(email == null || email.isEmpty()) {
            return ResponseEntity.badRequest().body("Email required");
        }

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("email", email);

        return ResponseEntity.ok(response);
    }
}
