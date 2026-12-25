package com.occasio.service;

import com.occasio.dto.auth.AuthResponse;
import com.occasio.dto.auth.LoginRequest;
import com.occasio.dto.auth.MeResponse;
import com.occasio.dto.auth.RegisterRequest;
import com.occasio.dto.auth.ResetPasswordRequest;
import com.occasio.dto.auth.VerifyOtpRequest;
import org.springframework.stereotype.Service;

/** Module 2: identity. Rules: ADMIN cannot be chosen at signup; login blocked until email verified; generic messages for OTP and reset. */
@Service
public class AuthService {

    /** Returned to the controller, which puts accessToken into the HttpOnly cookie. */
    public record Session(AuthResponse user, String accessToken) {
    }

    public void register(RegisterRequest request) {
        throw new UnsupportedOperationException("Module 2: AuthService.register not implemented");
    }

    public Session verifyOtp(VerifyOtpRequest request) {
        throw new UnsupportedOperationException("Module 2: AuthService.verifyOtp not implemented");
    }

    public void resendOtp(String email) {
        throw new UnsupportedOperationException("Module 2: AuthService.resendOtp not implemented");
    }

    public Session login(LoginRequest request) {
        throw new UnsupportedOperationException("Module 2: AuthService.login not implemented");
    }

    public Session adminLogin(LoginRequest request) {
        throw new UnsupportedOperationException("Module 2: AuthService.adminLogin not implemented");
    }

    public void logout(Long userId) {
        throw new UnsupportedOperationException("Module 2: AuthService.logout not implemented");
    }

    public MeResponse me(Long userId) {
        throw new UnsupportedOperationException("Module 2: AuthService.me not implemented");
    }

    public void forgotPassword(String email) {
        throw new UnsupportedOperationException("Module 2: AuthService.forgotPassword not implemented");
    }

    public void resetPassword(ResetPasswordRequest request) {
        throw new UnsupportedOperationException("Module 2: AuthService.resetPassword not implemented");
    }
}
