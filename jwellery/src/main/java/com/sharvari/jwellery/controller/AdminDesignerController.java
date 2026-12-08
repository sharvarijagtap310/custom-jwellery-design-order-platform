
package com.sharvari.jwellery.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharvari.jwellery.dto.DesignerCreateRequest;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.service.UserService;

@RestController
@RequestMapping("/api/admin/designers")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminDesignerController {

    private final UserService userService;
    private final UserRepository userRepository;

    public AdminDesignerController(
            UserService userService,
            UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    // Create Designer
    @PostMapping
    public ResponseEntity<?> createDesigner(
            @Valid @RequestBody DesignerCreateRequest request) {

        try {
            User designer = userService.createDesigner(
                request.getFullName(),
                request.getEmail(),
                request.getPhone(),
                request.getPassword()
            );

            return ResponseEntity.status(HttpStatus.CREATED).body(
                Map.of(
                    "message", "Designer account created successfully!",
                    "id", designer.getId(),
                    "fullName", designer.getFullName(),
                    "email", designer.getEmail(),
                    "role", designer.getRole().name()
                )
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                Map.of("message", e.getMessage())
            );
        }
    }

    // Get All Designers
    @GetMapping
    public ResponseEntity<?> getAllDesigners() {

        List<Map<String, Object>> designers = userRepository.findAll()
            .stream()
            .filter(user -> user.getRole() == User.Role.DESIGNER)
            .map(user -> Map.<String, Object>of(
                "id", user.getId(),
                "fullName", user.getFullName(),
                "email", user.getEmail(),
                "phone", user.getPhone(),
                "role", user.getRole().name()
            ))
            .collect(Collectors.toList());

        return ResponseEntity.ok(designers);
    }
}
