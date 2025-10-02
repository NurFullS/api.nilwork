package com.back.workback.service;

import com.back.workback.model.Auth;
import com.back.workback.repository.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AuthRepository authRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Auth updateUser(Long userId, Auth updatedUser) {
        Auth user = authRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (updatedUser.getUsername() != null)
            user.setUsername(updatedUser.getUsername());
        if (updatedUser.getEmail() != null)
            user.setEmail(updatedUser.getEmail());
        if (updatedUser.getPassword() != null)
            user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));

        return authRepository.save(user);
    }

    public void updateRefreshToken(Long userId, String refreshToken) {
        Auth user = authRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setRefreshToken(refreshToken);
        authRepository.save(user);
    }

    public void deleteUser(Long userId) {
        authRepository.deleteById(userId);
    }

    
}
