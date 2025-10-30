package com.example.UserManagementSystem.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.UserManagementSystem.entity.User;
import com.example.UserManagementSystem.repository.UserRepository;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository repo;

    // Create (Save new user)
    @PostMapping
    public User saveUser(@RequestBody User user) {
        return repo.save(user);
    }

    // Read (View all users)
    @GetMapping
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // Update user
    @PutMapping("/{email}")
    public User updateUser(@PathVariable String email, @RequestBody User updatedUser) {
        User user = repo.findById(email).orElseThrow();
        user.setUsername(updatedUser.getUsername());
        user.setPassword(updatedUser.getPassword());
        return repo.save(user);
    }

    // Delete user
    @DeleteMapping("/{email}")
    public String deleteUser(@PathVariable String email) {
        repo.deleteById(email);
        return "Deleted user with email: " + email;
    }
}