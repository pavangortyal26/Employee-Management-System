package com.example.ems.service;

import com.example.ems.entity.Role;
import com.example.ems.entity.User;
import com.example.ems.repository.RoleRepository;
import com.example.ems.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public User register(String username, String password, String rolePlain) {
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }
        String roleName = "ROLE_" + rolePlain.toUpperCase();
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));
        User user = User.builder()
                .username(username)
                .password("{noop}" + password) // demo only
                .roles(Collections.singleton(role))
                .enabled(true)
                .build();
        return userRepository.save(user);
    }
}
