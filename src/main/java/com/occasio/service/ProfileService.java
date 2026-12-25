package com.occasio.service;

import com.occasio.dto.user.ProfileRequest;
import com.occasio.dto.user.ProfileResponse;
import org.springframework.stereotype.Service;

/** Module 2: own profile. Organizer profile fields are handled in Module 3. */
@Service
public class ProfileService {

    public ProfileResponse getProfile(Long userId) {
        throw new UnsupportedOperationException("Module 2: ProfileService.getProfile not implemented");
    }

    public ProfileResponse updateProfile(Long userId, ProfileRequest request) {
        throw new UnsupportedOperationException("Module 2: ProfileService.updateProfile not implemented");
    }

    public ProfileResponse getOrganizerProfile(Long userId) {
        throw new UnsupportedOperationException("Module 3: ProfileService.getOrganizerProfile not implemented");
    }

    public ProfileResponse updateOrganizerProfile(Long userId, ProfileRequest request) {
        throw new UnsupportedOperationException("Module 3: ProfileService.updateOrganizerProfile not implemented");
    }
}
