package com.occasio.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.occasio.dto.common.ApiErrorResponse;
import com.occasio.enums.ErrorCode;
import com.occasio.security.JwtAuthenticationEntryPoint;
import com.occasio.security.JwtAuthenticationFilter;
import com.occasio.security.RateLimitFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.boot.actuate.autoconfigure.security.servlet.EndpointRequest;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.Map;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    /** Endpoints that need no sign-in. Paths are relative to the /api context path. */
    private static final String[] PUBLIC_AUTH_ENDPOINTS = {
            "/auth/register",
            "/auth/verify-otp",
            "/auth/resend-otp",
            "/auth/login",
            "/auth/admin/login",
            "/auth/forgot-password",
            "/auth/reset-password"
    };

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   JwtAuthenticationFilter jwtFilter,
                                                   RateLimitFilter rateLimitFilter,
                                                   JwtAuthenticationEntryPoint entryPoint,
                                                   ObjectMapper objectMapper) throws Exception {
        http
            // Cookie auth is protected by SameSite=Lax plus JSON-only APIs; no form posts exist.
            .csrf(csrf -> csrf.disable())
            .cors(Customizer.withDefaults())
            .httpBasic(basic -> basic.disable())
            .formLogin(form -> form.disable())
            .logout(logout -> logout.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(ex -> ex
                    .authenticationEntryPoint(entryPoint)
                    .accessDeniedHandler((request, response, denied) -> {
                        response.setStatus(403);
                        response.setContentType("application/json");
                        objectMapper.writeValue(response.getOutputStream(),
                                new ApiErrorResponse("You are not allowed to do this.",
                                        ErrorCode.FORBIDDEN.name(), Map.of()));
                    }))
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                    .requestMatchers("/error").permitAll()
                    .requestMatchers(PUBLIC_AUTH_ENDPOINTS).permitAll()
                    .requestMatchers(HttpMethod.GET, "/events", "/events/**").permitAll()
                    .requestMatchers("/webhooks/razorpay").permitAll()
                    .requestMatchers(EndpointRequest.to("health")).permitAll()
                    .requestMatchers("/actuator/health", "/actuator/health/**",
                            "/api/actuator/health", "/api/actuator/health/**").permitAll()
                    .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()
                    .requestMatchers("/auth/me", "/auth/logout").authenticated()
                    .requestMatchers("/participant/**").hasRole("PARTICIPANT")
                    .requestMatchers("/organizer/**").hasRole("ORGANIZER")
                    .requestMatchers("/admin/**").hasRole("ADMIN")
                    .requestMatchers("/payments/**").hasAnyRole("PARTICIPANT", "ORGANIZER")
                    .requestMatchers("/notifications/**").authenticated()
                    .anyRequest().authenticated())
            .addFilterBefore(rateLimitFilter, UsernamePasswordAuthenticationFilter.class)
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /** Used by the login service. Built from CustomUserDetailsService and the BCrypt PasswordEncoder. */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    /** Filters are added to the security chain only; stop Spring Boot registering them a second time. */
    @Bean
    public FilterRegistrationBean<JwtAuthenticationFilter> jwtFilterRegistration(JwtAuthenticationFilter filter) {
        FilterRegistrationBean<JwtAuthenticationFilter> registration = new FilterRegistrationBean<>(filter);
        registration.setEnabled(false);
        return registration;
    }

    @Bean
    public FilterRegistrationBean<RateLimitFilter> rateLimitFilterRegistration(RateLimitFilter filter) {
        FilterRegistrationBean<RateLimitFilter> registration = new FilterRegistrationBean<>(filter);
        registration.setEnabled(false);
        return registration;
    }
}
