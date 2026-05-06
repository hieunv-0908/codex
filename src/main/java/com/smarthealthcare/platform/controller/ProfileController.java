package com.smarthealthcare.platform.controller;

import com.smarthealthcare.platform.dto.ProfileRequest;
import com.smarthealthcare.platform.dto.ProfileResponse;
import com.smarthealthcare.platform.entity.User;
import com.smarthealthcare.platform.service.CurrentUserService;
import com.smarthealthcare.platform.service.ProfileService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {
    private final CurrentUserService currentUserService;
    private final ProfileService profileService;

    public ProfileController(CurrentUserService currentUserService, ProfileService profileService) {
        this.currentUserService = currentUserService;
        this.profileService = profileService;
    }

    @GetMapping("/me")
    public ProfileResponse me(Authentication authentication) {
        User user = currentUserService.requireCurrentUser(authentication);
        return profileService.getProfile(user);
    }

    @PutMapping("/me")
    public ProfileResponse update(Authentication authentication, @Valid @RequestBody ProfileRequest request) {
        User user = currentUserService.requireCurrentUser(authentication);
        return profileService.updateProfile(user, request);
    }
}
