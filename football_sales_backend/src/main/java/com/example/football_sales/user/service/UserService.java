package com.example.football_sales.user.service;

import com.example.football_sales.common.exception.BusinessException;
import com.example.football_sales.user.entity.User;
import com.example.football_sales.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User createUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new BusinessException("Email already in use");
        }

        if (userRepository.existsByCin(user.getCin())) {
            throw new BusinessException("CIN already in use");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    public User getByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User not found"));
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("User not found"));
    }
}
