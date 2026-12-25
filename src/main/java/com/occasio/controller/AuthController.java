package com.occasio.controller;

import com.occasio.dto.auth.AuthResponse;
import com.occasio.dto.auth.ForgotPasswordRequest;
import com.occasio.dto.auth.LoginRequest;
import com.occasio.dto.auth.MeResponse;
import com.occasio.dto.auth.RegisterRequest;
import com.occasio.dto.auth.ResendOtpRequest;
import com.occasio.dto.auth.ResetPasswordRequest;
import com.occasio.dto.auth.VerifyOtpRequest;
import com.occasio.dto.common.MessageResponse;
import com.occasio.security.JwtService;
import com.occasio.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Auth endpoints. Paths are relative to the /api context path.
 * Thin layer: validates input, calls AuthService, sets the HttpOnly cookie.
 * No business rules here.
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<MessageResponse> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new MessageResponse("Account created. Enter the OTP sent to your email."));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<AuthResponse> verifyOtp(@Valid @RequestBody VerifyOtpRequest request) {
        AuthService.Session session = authService.verifyOtp(request);
        return sessionResponse(session);
    }

    /** Always returns the same message, so it does not reveal whether the email exists. */
    @PostMapping("/resend-otp")
    public ResponseEntity<MessageResponse> resendOtp(@Valid @RequestBody ResendOtpRequest request) {
        authService.resendOtp(request.email());
        return ResponseEntity.ok(new MessageResponse(GENERIC_OTP_MESSAGE));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return sessionResponse(authService.login(request));
    }

    @PostMapping("/admin/login")
    public ResponseEntity<AuthResponse> adminLogin(@Valid @RequestBody LoginRequest request) {
        return sessionResponse(authService.adminLogin(request));
    }

    @PostMapping("/logout")
    public ResponseEntity<MessageResponse> logout(Authentication authentication) {
        authService.logout(currentUserId(authentication));
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, jwtService.clearAccessCookie().toString())
                .body(new MessageResponse("Signed out."));
    }

    @GetMapping("/me")
    public ResponseEntity<MeResponse> me(Authentication authentication) {
        return ResponseEntity.ok(authService.me(currentUserId(authentication)));
    }

    /** Always returns the same message, so it does not reveal whether the email exists. */
    @PostMapping("/forgot-password")
    public ResponseEntity<MessageResponse> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        authService.forgotPassword(request.email());
        return ResponseEntity.ok(new MessageResponse(GENERIC_OTP_MESSAGE));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<MessageResponse> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        authService.resetPassword(request);
        return ResponseEntity.ok(new MessageResponse("Password updated. Please sign in again."));
    }

    private static final String GENERIC_OTP_MESSAGE =
            "If this email is registered, a one-time code has been sent.";

    private ResponseEntity<AuthResponse> sessionResponse(AuthService.Session session) {
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, jwtService.buildAccessCookie(session.accessToken()).toString())
                .body(session.user());
    }

    /** The JWT subject is the user id (see JwtService), so the principal name is that id. */
    private static Long currentUserId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
