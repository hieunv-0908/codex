package com.smarthealthcare.platform.service;

import com.smarthealthcare.platform.entity.User;
import com.smarthealthcare.platform.exception.ResourceNotFoundException;
import com.smarthealthcare.platform.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserService {
    private final UserRepository userRepository;

    public CurrentUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User requireCurrentUser(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            throw new ResourceNotFoundException("Authenticated user was not found");
        }
        return userRepository.findWithProfileByUsername(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Authenticated user was not found"));
    }
}
