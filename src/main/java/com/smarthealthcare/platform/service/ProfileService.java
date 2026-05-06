package com.smarthealthcare.platform.service;

import com.smarthealthcare.platform.dto.ProfileRequest;
import com.smarthealthcare.platform.dto.ProfileResponse;
import com.smarthealthcare.platform.entity.Role;
import com.smarthealthcare.platform.entity.Specialty;
import com.smarthealthcare.platform.entity.User;
import com.smarthealthcare.platform.entity.UserProfile;
import com.smarthealthcare.platform.exception.BadRequestException;
import com.smarthealthcare.platform.exception.ResourceNotFoundException;
import com.smarthealthcare.platform.repository.SpecialtyRepository;
import com.smarthealthcare.platform.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfileService {
    private final UserRepository userRepository;
    private final SpecialtyRepository specialtyRepository;
    private final ProfileMapper profileMapper;

    public ProfileService(UserRepository userRepository, SpecialtyRepository specialtyRepository, ProfileMapper profileMapper) {
        this.userRepository = userRepository;
        this.specialtyRepository = specialtyRepository;
        this.profileMapper = profileMapper;
    }

    public ProfileResponse getProfile(User user) {
        return profileMapper.toResponse(user);
    }

    @Transactional
    public ProfileResponse updateProfile(User user, ProfileRequest request) {
        User managed = userRepository.findWithProfileByUsername(user.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User was not found"));
        UserProfile profile = managed.getProfile();
        profile.setFullName(request.fullName());
        profile.setEmail(request.email());
        profile.setPhone(request.phone());
        profile.setAddress(request.address());
        profile.setDateOfBirth(request.dateOfBirth());
        profile.setGender(request.gender());
        if (managed.getRole() == Role.DOCTOR) {
            if (request.specialtyId() == null) {
                throw new BadRequestException("Doctor profile requires a specialtyId");
            }
            Specialty specialty = specialtyRepository.findById(request.specialtyId())
                    .orElseThrow(() -> new ResourceNotFoundException("Specialty was not found"));
            profile.setSpecialty(specialty);
            profile.setProfessionalTitle(request.professionalTitle());
        } else {
            profile.setSpecialty(null);
            profile.setProfessionalTitle(null);
        }
        return profileMapper.toResponse(managed);
    }
}
