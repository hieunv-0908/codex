package com.smarthealthcare.platform.service;

import com.smarthealthcare.platform.dto.ProfileResponse;
import com.smarthealthcare.platform.entity.Specialty;
import com.smarthealthcare.platform.entity.User;
import com.smarthealthcare.platform.entity.UserProfile;
import org.springframework.stereotype.Component;

@Component
public class ProfileMapper {
    public ProfileResponse toResponse(User user) {
        UserProfile profile = user.getProfile();
        Specialty specialty = profile.getSpecialty();
        return new ProfileResponse(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                profile.getFullName(),
                profile.getEmail(),
                profile.getPhone(),
                profile.getAddress(),
                profile.getDateOfBirth(),
                profile.getGender(),
                specialty == null ? null : specialty.getId(),
                specialty == null ? null : specialty.getName(),
                profile.getProfessionalTitle());
    }
}
