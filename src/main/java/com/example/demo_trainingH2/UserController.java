package com.example.demo_trainingH2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User API", description = "API endpoints for User microservice")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // API to Insert a User
    @Operation(summary = "Add new user", description = "API to add new user to the database")
    @PostMapping("/add")
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    // API to see all users (Optional, for testing)
    @Operation(summary = "View all users", description = "To list all users from the database")
    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}