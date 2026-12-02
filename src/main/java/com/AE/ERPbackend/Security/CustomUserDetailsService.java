
package com.AE.ERPbackend.Security;

import com.AE.ERPbackend.UserLogin.UserEntity;
import com.AE.ERPbackend.UserLogin.UserRepository;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        UserEntity user = userRepository
                .findByUsername(username.trim())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String role = user.getRole();

        if (!role.startsWith("ROLE_")) {
            role = "ROLE_" + role;
        }

        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(List.of(
                        new org.springframework.security.core.authority.SimpleGrantedAuthority(role)))
                .disabled(!user.isEnabled())
                .build();
    }
}
