package com.back.workback.controller;

import com.back.workback.DTO.AuthReqDTO;
import com.back.workback.model.Auth;
import com.back.workback.repository.AuthRepository;
import com.back.workback.service.AuthService;
import com.back.workback.service.JwtService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @Autowired
    private AuthRepository authRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ================== REGISTER ==================
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AuthReqDTO request) {
        if (authRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        Auth user = new Auth();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        authRepository.save(user);

        String token = jwtService.generateToken(user);

        ResponseCookie cookie = ResponseCookie.from("authToken", token)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(7 * 24 * 60 * 60) // 7 дней
                .sameSite("Lax")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body("Registration successful");
    }

    // ================== LOGIN ==================
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthReqDTO request) {
        Auth user = authRepository.findByEmail(request.getEmail()).orElse(null);
        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        String token = jwtService.generateToken(user);

        ResponseCookie cookie = ResponseCookie.from("authToken", token)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(7 * 24 * 60 * 60) // 7 дней
                .sameSite("Lax")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body("Login successful");
    }

    // ================== GET CURRENT USER ==================
    @GetMapping("/me")
    public ResponseEntity<Auth> getMe(@AuthenticationPrincipal Auth currentUser) {
        return ResponseEntity.ok(currentUser);
    }

    // ================== UPDATE USER ==================
    @PutMapping("/update-me")
    public ResponseEntity<Auth> updateMe(
            @AuthenticationPrincipal Auth currentUser,
            @RequestBody Auth updatedUser) {

        if (updatedUser.getPhoneNumber() != null) currentUser.setPhoneNumber(updatedUser.getPhoneNumber());
        if (updatedUser.getUsername() != null) currentUser.setUsername(updatedUser.getUsername());
        if (updatedUser.getEmail() != null) currentUser.setEmail(updatedUser.getEmail());

        authRepository.save(currentUser);
        return ResponseEntity.ok(currentUser);
    }

    // ================== DELETE ACCOUNT ==================
    @DeleteMapping("/delete-account")
    public ResponseEntity<String> deleteAccount(@AuthenticationPrincipal Auth currentUser) {
        authService.deleteUser(currentUser.getId());
        return ResponseEntity.ok("Account deleted successfully");
    }
}
