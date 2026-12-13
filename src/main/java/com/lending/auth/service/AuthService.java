package com.lending.auth.service;

import com.lending.auth.dto.*;
import com.lending.auth.entity.*;
import com.lending.auth.repository.UserRepository;
import com.lending.auth.security.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwt;

    public AuthService(UserRepository users, PasswordEncoder encoder, AuthenticationManager manager, JwtService jwt) {
        this.users = users;
        this.encoder = encoder;
        this.authenticationManager = manager;
        this.jwt = jwt;
    }

    @Transactional
    public void signup(SignupRequest request) {
        String email = request.email().trim().toLowerCase();
        if (users.existsByEmail(email)) throw new IllegalArgumentException("An account with this email already exists");
        users.save(new User(email, encoder.encode(request.password()), Role.CUSTOMER));
    }

    public AuthResponse login(LoginRequest request) {
        Authentication result = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.email().trim().toLowerCase(), request.password()));
        UserDetails details = (UserDetails) result.getPrincipal();
        if (!(details instanceof CustomUserDetails principal))
            throw new IllegalStateException("Unexpected principal type");
        return new AuthResponse(jwt.generateAccessToken(principal), "Bearer", principal.getRole().name());
    }
}
