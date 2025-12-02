package com.example.loan.api.controller;

import com.example.loan.api.dto.request.AuthRequest;
import com.example.loan.api.dto.response.AuthResponse;
import com.example.loan.common.security.JwtUtil;
import com.example.loan.domain.model.User;
import com.example.loan.domain.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        if (userRepository.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("username exists");
        }
        User u = User.builder()
                .username(req.getUsername())
                .password(passwordEncoder.encode(req.getPassword()))
                .roles(java.util.Set.of(com.example.loan.domain.enums.Role.ROLE_USER))
                .build();
        userRepository.save(u);
        return ResponseEntity.ok("ok");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req) {
        User u = userRepository.findByUsername(req.getUsername()).orElseThrow(() -> new RuntimeException("invalid"));
        if (!passwordEncoder.matches(req.getPassword(), u.getPassword())) throw new RuntimeException("invalid");
        var roles = u.getRoles().stream().map(Enum::name).collect(Collectors.toSet());
        String token = jwtUtil.generateToken(u.getUsername(), roles);
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
