package com.smarthealthcare.platform.controller;

import com.smarthealthcare.platform.dto.LoginResponse;
import com.smarthealthcare.platform.dto.RegisterRequest;
import com.smarthealthcare.platform.entity.User;
import com.smarthealthcare.platform.service.AuthService;
import com.smarthealthcare.platform.service.CurrentUserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final CurrentUserService currentUserService;

    public AuthController(AuthService authService, CurrentUserService currentUserService) {
        this.authService = authService;
        this.currentUserService = currentUserService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public LoginResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @GetMapping("/login")
    public LoginResponse login(Authentication authentication) {
        User user = currentUserService.requireCurrentUser(authentication);
        return authService.login(user);
    }
}
