
package com.sharvari.jwellery.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Public customer registration
    public User registerUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(User.Role.CUSTOMER);

        return userRepository.save(user);
    }

    // Admin creates a designer account
    public User createDesigner(String fullName, String email,
                               String phone, String password) {

        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already registered!");
        }

        User designer = new User();

        designer.setFullName(fullName);
        designer.setEmail(email);
        designer.setPhone(phone);
        designer.setPassword(passwordEncoder.encode(password));
        designer.setRole(User.Role.DESIGNER);

        return userRepository.save(designer);
    }

    // User login
    public User authenticateUser(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("Invalid email or password!"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid email or password!");
        }

        return user;
    }
}