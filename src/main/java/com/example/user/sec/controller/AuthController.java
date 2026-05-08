package com.example.user.sec.controller;

import com.example.user.dtos.UserDto;
import com.example.user.entities.User;
import com.example.user.repositories.UserRepository;
import com.example.user.sec.dto.AuthResponse;
import com.example.user.sec.dto.LoginRequest;
import com.example.user.sec.dto.RegisterRequest;
import com.example.user.sec.security.JwtAuthFilter;
import com.example.user.sec.security.JwtUil;
import io.jsonwebtoken.Jwt;
import jakarta.transaction.Status;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtAuthFilter jwtAuthFilter;

    @PostMapping("/register")
    public ResponseEntity<Void> registerUser(@RequestBody @Valid RegisterRequest dto) {
        String email = dto.getEmail();
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email deja utilisé");
        }
        User user = new User();
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(User.Role.USER);
        user.setEmail(email);
        user.setUsername(dto.getUsername());
        userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
public final JwtUil jwtUil;
        @PostMapping("/login")
        public ResponseEntity<AuthResponse> loginUser (@RequestBody @Valid LoginRequest dto){
authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(
                dto.getEmail(),
                dto.getPassword()
        )
);
              String token=  jwtUil.generationToken(dto.getEmail());

return ResponseEntity.ok(new AuthResponse(token));
        }
}
