
package com.AE.ERPbackend.UserLogin;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // LOGIN

    public boolean login(String username, String password) {

        if (username == null || password == null ||
                username.isBlank() || password.isBlank()) {
            return false;
        }

        return userRepository.findByUsername(username.trim())
                .filter(UserEntity::isEnabled)
                .map(user -> passwordEncoder.matches(
                        password,
                        user.getPassword()))
                .orElse(false);
    }

    // REGISTER
    public UserEntity register(String username, String password, String role, String id) {

        if (username == null || username.isBlank()
                || password == null || password.isBlank()
                || role == null || role.isBlank()) {
            throw new IllegalArgumentException(
                    "Username and password are required");
        }

        if (userRepository.findByUsername(username.trim()).isPresent()) {
            throw new IllegalArgumentException(
                    "Username already exists");
        }

        UserEntity user = new UserEntity();

        user.setUsername(username.trim());

        // BCrypt password hashing
        user.setPassword(passwordEncoder.encode(password));

        user.setRole(role);

        user.setEnabled(true);
        user.setId(id == null || id.isBlank()
                ? UUID.randomUUID().toString()
                : id.trim());
        return userRepository.save(user);
    }
}
