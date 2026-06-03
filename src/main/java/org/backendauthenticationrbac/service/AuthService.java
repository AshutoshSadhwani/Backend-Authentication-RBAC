package org.backendauthenticationrbac.service;

import org.backendauthenticationrbac.dto.AuthResponse;
import org.backendauthenticationrbac.dto.LoginRequest;
import org.backendauthenticationrbac.dto.RegisterRequest;
import org.backendauthenticationrbac.entity.Role;
import org.backendauthenticationrbac.entity.User;
import org.backendauthenticationrbac.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private JwtService jwtService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public String register(RegisterRequest registerRequest) {
        User user=new User();
        user.setName(registerRequest.getName());
        user.setEmail(registerRequest.getEmail());
        user.setPassword( passwordEncoder.encode(  registerRequest.getPassword()));
        user.setRole(registerRequest.getRole());

        userRepository.save(user);
        return "User Registered";
    }


    public AuthResponse login(LoginRequest loginRequest){

        User user = userRepository
                .findByEmail(loginRequest.getEmail())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Invalid email or password"));

        if(passwordEncoder.matches(
                loginRequest.getPassword(),
                user.getPassword())) {

            String token =
                    jwtService.generateToken(
                            user.getEmail());

            AuthResponse response =
                    new AuthResponse();

            response.setToken(token);
            response.setEmail(user.getEmail());
            response.setRole(user.getRole().name());

            return response;
        }

        throw new RuntimeException(
                "Invalid Credentials");
    }

}
