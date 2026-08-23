package com.root.taskmanager.services;

import com.root.taskmanager.dtos.JwtResponse;
import com.root.taskmanager.dtos.LoginRequest;
import com.root.taskmanager.dtos.RegisterRequest;
import com.root.taskmanager.entities.User;
import com.root.taskmanager.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public JwtResponse register(RegisterRequest request){
        if (userRepository.existsByEmail(request.email()) || userRepository.existsByUsername(request.username()))
            return null;
        userRepository.save(
                User.builder()
                        .firstname(request.firstname())
                        .lastname(request.lastname())
                        .email(request.email())
                        .username(request.username())
                        .password(
                                passwordEncoder.encode(request.password())
                        )
                        .build()
        );

        return login(LoginRequest.builder()
                    .email(request.email())
                    .password(request.password())
                    .build()
                );
    }

    public JwtResponse login(LoginRequest request){
        Optional<User> user = userRepository.findByEmail(request.email());
        if (user.isEmpty() || !passwordEncoder.matches(request.password(), user.get().getPassword()))
            return null;
        return JwtResponse.builder()
                .token(jwtService.generateTocken(request.email()))
                .build();
    }
}
