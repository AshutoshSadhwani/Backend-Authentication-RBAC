package org.backendauthenticationrbac.service;

import org.backendauthenticationrbac.entity.User;
import org.backendauthenticationrbac.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User getUserDetails(){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String email=authentication.getName();

        return userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));
    }
}
