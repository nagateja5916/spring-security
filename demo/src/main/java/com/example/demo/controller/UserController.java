
package com.example.demo.controller;

import com.example.demo.dto.UserProfile;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @GetMapping("/user/profile")
    public String userProfile() {
        return "Welcome to User Profile";
    }

    @GetMapping("/user/profile/{username}")
    @PostAuthorize("returnObject.username == authentication.name")
    public UserProfile getProfile(@PathVariable String username) {

        return new UserProfile(
                username,
                username + "@gmail.com"
        );
    }
    @GetMapping("/user/current-user")
    public String getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return "Logged-in user: " + authentication.getName();
    }
}