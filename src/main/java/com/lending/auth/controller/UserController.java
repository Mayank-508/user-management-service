package com.lending.auth.controller;

import com.lending.auth.dto.MeResponse;
import com.lending.auth.security.CustomUserDetails;
import com.lending.auth.service.ProfileService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final ProfileService profiles;

    public UserController(ProfileService profiles) {
        this.profiles = profiles;
    }

    @GetMapping("/me")
    public MeResponse me(@AuthenticationPrincipal CustomUserDetails principal) {
        return profiles.getMe(principal);
    }
}
