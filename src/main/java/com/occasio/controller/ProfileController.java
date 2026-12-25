package com.occasio.controller;

import com.occasio.dto.user.ProfileRequest;
import com.occasio.dto.user.ProfileResponse;
import com.occasio.service.ProfileService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * Own profile (/me) and organizer profile (/organizer/profile).
 * Required service methods: ProfileService.getProfile(Long), updateProfile(Long, ProfileRequest),
 * getOrganizerProfile(Long), updateOrganizerProfile(Long, ProfileRequest).
 */
@RestController
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/me")
    public ResponseEntity<ProfileResponse> getMe(Authentication authentication) {
        return ResponseEntity.ok(profileService.getProfile(userId(authentication)));
    }

    @PatchMapping("/me")
    public ResponseEntity<ProfileResponse> updateMe(Authentication authentication,
                                                    @Valid @RequestBody ProfileRequest request) {
        return ResponseEntity.ok(profileService.updateProfile(userId(authentication), request));
    }

    @GetMapping("/organizer/profile")
    public ResponseEntity<ProfileResponse> getOrganizerProfile(Authentication authentication) {
        return ResponseEntity.ok(profileService.getOrganizerProfile(userId(authentication)));
    }

    @PatchMapping("/organizer/profile")
    public ResponseEntity<ProfileResponse> updateOrganizerProfile(Authentication authentication,
                                                                  @Valid @RequestBody ProfileRequest request) {
        return ResponseEntity.ok(profileService.updateOrganizerProfile(userId(authentication), request));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
