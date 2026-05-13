package com.example.practicaparcial.auth.service;


import com.example.practicaparcial.auth.dto.AuthResponse;
import com.example.practicaparcial.auth.dto.LoginRequest;
import com.example.practicaparcial.auth.dto.RegisterRequest;
import com.example.practicaparcial.user.domain.Role;
import com.example.practicaparcial.user.domain.User;
import com.example.practicaparcial.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.net.PasswordAuthentication;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(RegisterRequest registerRequest){
        if (userRepository.findByEmail(registerRequest.getEmail()).isPresent()){
            throw new RuntimeException(("El email ya esta registrado"));
        }

        User user = new User();
        user.setName(registerRequest.getName());
        user.setEmail(registerRequest.getEmail());

        //importante
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole(Role.USER);

        userRepository.save(user);

        return new AuthResponse("Usuario registrado correctamente", user.getRole().name());
    }

    public AuthResponse login(LoginRequest loginRequest){
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("credenciales invalidas"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())){
            throw new RuntimeException("Credenciales invalidas");
        }

        return new AuthResponse("Login correcto", user.getRole().name());
    }

}
