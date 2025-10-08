package com.dsbd.project.controller;

import com.dsbd.project.entity.User;
import com.dsbd.project.security.AuthResponse;
import com.dsbd.project.service.ProjectUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    @Autowired
    private ProjectUserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.addUser(user);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody User user) {
        return userService.login(user);
    }

    @GetMapping("/me")
    public User me(@AuthenticationPrincipal UserDetails principal) {
        if (principal == null) return null;
        return userService.getByEmail(principal.getUsername()).orElse(null);
    }

    @PatchMapping("/me/credit/toup")
    public User topUp(@AuthenticationPrincipal UserDetails principal, @RequestBody TopUpRequest req) {
        return userService.topUpCredit(principal.getUsername(), req.getAmount());
    }
}


