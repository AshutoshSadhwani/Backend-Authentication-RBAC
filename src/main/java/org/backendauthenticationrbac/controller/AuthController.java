package org.backendauthenticationrbac.controller;

import org.backendauthenticationrbac.dto.AuthResponse;
import org.backendauthenticationrbac.dto.LoginRequest;
import org.backendauthenticationrbac.dto.RegisterRequest;
import org.backendauthenticationrbac.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest registerRequest){
        return authService.register(registerRequest);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest loginRequest){
        return  authService.login(loginRequest);
    }
}
