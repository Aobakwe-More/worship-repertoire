package com.aobakwemakesstuff.worship_repertoire.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aobakwemakesstuff.worship_repertoire.JwtUtil;
import com.aobakwemakesstuff.worship_repertoire.User;
import com.aobakwemakesstuff.worship_repertoire.dto.LoginRequest;
import com.aobakwemakesstuff.worship_repertoire.dto.LoginResponse;
import com.aobakwemakesstuff.worship_repertoire.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

     @GetMapping("/login")
    public LoginResponse getUserByUsername(@RequestBody LoginRequest loginRequest) {
        User user = userRepository.findByUsername(loginRequest.getUsername())
            .orElseThrow(() -> new RuntimeException("User not found with username: " + loginRequest.getUsername()));
        
        
        boolean matches = passwordEncoder.matches(loginRequest.getPassword(), user.getPassword());
        
        if(matches) {
            String token = jwtUtil.generateToken(user.getUsername()); 
            return new LoginResponse(token, user.getUsername(), user.getRole().name());
        }
        throw new RuntimeException("Invalid password");
    }
}
