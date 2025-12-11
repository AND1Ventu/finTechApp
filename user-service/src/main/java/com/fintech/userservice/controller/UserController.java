package com.fintech.userservice.controller;

import com.fintech.userservice.model.User;
import com.fintech.userservice.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing Users.
 * <p>
 * Exposes endpoints to create, retrieve, and list users.
 * Used by the Risk Scoring Engine to fetch user details and internal scores.
 * </p>
 */
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    /**
     * Constructor for dependency injection.
     *
     * @param userRepository The User repository.
     */
    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Retrieves a user by their unique ID.
     *
     * @param id The ID of the user.
     * @return ResponseEntity containing the User object if found, or 404 Not Found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Creates a new user.
     *
     * @param user The User object to create.
     * @return The created User.
     */
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }
    
    /**
     * Retrieves all users.
     * 
     * @return List of all users.
     */
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
