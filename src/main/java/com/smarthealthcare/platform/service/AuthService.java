package com.smarthealthcare.platform.service;

import com.smarthealthcare.platform.dto.LoginResponse;
import com.smarthealthcare.platform.dto.RegisterRequest;
import com.smarthealthcare.platform.entity.Role;
import com.smarthealthcare.platform.entity.Specialty;
import com.smarthealthcare.platform.entity.User;
import com.smarthealthcare.platform.entity.UserProfile;
import com.smarthealthcare.platform.exception.BadRequestException;
import com.smarthealthcare.platform.exception.ResourceNotFoundException;
import com.smarthealthcare.platform.repository.SpecialtyRepository;
import com.smarthealthcare.platform.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final SpecialtyRepository specialtyRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, SpecialtyRepository specialtyRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.specialtyRepository = specialtyRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public LoginResponse register(RegisterRequest request) {
        String username = normalizeUsername(request.username());
        if (userRepository.existsByUsername(username)) {
            throw new BadRequestException("Username already exists");
        }
        if (request.role() == Role.ADMIN) {
            throw new BadRequestException("Admin accounts must be created by system administration");
        }

        User user = new User();
        user.setUsername(username);
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setRole(request.role());
        user.setProfile(buildProfile(request));
        User saved = userRepository.save(user);
        return new LoginResponse(saved.getId(), saved.getUsername(), saved.getRole(), saved.getProfile().getFullName());
    }

    public LoginResponse login(User user) {
        return new LoginResponse(user.getId(), user.getUsername(), user.getRole(), user.getProfile().getFullName());
    }

    private UserProfile buildProfile(RegisterRequest request) {
        UserProfile profile = new UserProfile();
        profile.setFullName(request.fullName());
        profile.setEmail(request.email());
        profile.setPhone(request.phone());
        profile.setAddress(request.address());
        profile.setDateOfBirth(request.dateOfBirth());
        profile.setGender(request.gender());
        profile.setProfessionalTitle(request.role() == Role.DOCTOR ? request.professionalTitle() : null);
        if (request.role() == Role.DOCTOR) {
            if (request.specialtyId() == null) {
                throw new BadRequestException("Doctor profile requires a specialtyId");
            }
            Specialty specialty = specialtyRepository.findById(request.specialtyId())
                    .orElseThrow(() -> new ResourceNotFoundException("Specialty was not found"));
            profile.setSpecialty(specialty);
        }
        return profile;
    }

    private String normalizeUsername(String username) {
        return username.trim().toLowerCase();
    }
}
