package com.Project.backend.Service;

import com.Project.backend.Model.User;
import com.Project.backend.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User register(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already taken");
        }
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }
        // Always encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    // new: find by id
    public User findById(String id) {
        return userRepository.findById(id).orElse(null);
    }

    public User authenticate(String username, String rawPassword) {
        User user = findByUsername(username);
        if (user == null || rawPassword == null) return null;

        String stored = user.getPassword();
        if (stored == null) return null;

        if (passwordEncoder.matches(rawPassword, stored)) {
            return user;
        }

        if (stored.equals(rawPassword)) {
            user.setPassword(passwordEncoder.encode(rawPassword));
            userRepository.save(user); // persist upgraded hash
            return user;
        }

        return null;
    }
}
