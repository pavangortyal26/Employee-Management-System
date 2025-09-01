package com.example.ems.controller;

import com.example.ems.dto.RegisterUserDTO;
import com.example.ems.entity.User;
import com.example.ems.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/register")
    public ResponseEntity<User> register(@Validated @RequestBody RegisterUserDTO dto) {
        User created = userService.register(dto.getUsername(), dto.getPassword(), dto.getRole());
        return ResponseEntity.ok(created);
    }
}
