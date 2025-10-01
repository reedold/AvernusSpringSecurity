package com.anichat.avernusspringsecurity.service;


import com.anichat.avernusspringsecurity.repository.UserRepository;
import com.anichat.avernusspringsecurity.util.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
}
