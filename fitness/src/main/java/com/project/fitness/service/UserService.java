package com.project.fitness.service;

import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.fitness.Security.JwtUtils;
import com.project.fitness.dto.RegisterRequest;
import com.project.fitness.exception.UserNotFoundException;
import com.project.fitness.model.Users;
import com.project.fitness.repository.UserRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;

    public Users register(RegisterRequest request) {
        Users user = modelMapper.map(request, Users.class);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        return userRepository.save(user);
    }

    public String login(String email, String password) {

        // Step 1: authenticate using Spring Security
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );

        // Step 2: fetch user
        Users user = userRepository.findByEmail(email)
                .orElseThrow(() -> 
                    new UserNotFoundException("Invalid Credentials"));

        // Step 3: generate JWT
        return jwtUtils.generateToken(user);
    }
}
    