
package com.AE.ERPbackend.UserLogin;

import com.AE.ERPbackend.Security.JwtService;
import com.AE.ERPbackend.Security.CustomUserDetailsService;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    private final UserService authService;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    public UserController(
            UserService authService,
            JwtService jwtService,
            CustomUserDetailsService userDetailsService) {

        this.authService = authService;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    // LOGIN API
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody UserDTO request) {

        boolean authenticated = authService.login(
                request.getUsername(),
                request.getPassword());

        if (!authenticated) {
            return ResponseEntity.status(401).body(
                    Map.of("message", "Invalid username or password"));
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(
                request.getUsername().trim());

        String token = jwtService.generateToken(userDetails);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Login successful",
                        "username", userDetails.getUsername(),
                        "role", userDetails.getAuthorities()
                                .iterator().next().getAuthority(),
                        "tokenType", "Bearer",
                        "token", token));
    }

    // REGISTER API
    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody UserDTO request) {

        UserEntity user = authService.register(
                request.getUsername(),
                request.getPassword(),
                request.getRole(),
                request.getId());

        return ResponseEntity.ok(
                Map.of(
                        "message", "Registration successful",
                        "username", user.getUsername()));
    }
}
