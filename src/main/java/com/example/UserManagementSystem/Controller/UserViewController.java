package com.example.UserManagementSystem.Controller;

import com.example.UserManagementSystem.entity.User;
import com.example.UserManagementSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/users")
public class UserViewController {

    @Autowired
    private UserRepository repo;

    // Show Registration Page
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }
    @GetMapping("/list")
    public String viewUsers(Model model) {
        model.addAttribute("users", repo.findAll());
        return "users";
    }


    // Handle Form Submission
    @PostMapping("/save")
    public String saveUser(@ModelAttribute("user") User user) {
        repo.save(user);
        return "redirect:/users/list";
    }
    // Show update form
    @GetMapping("/edit/{email}")
    public String editUserForm(@PathVariable String email, Model model) {
        User user = repo.findById(email).orElseThrow();
        model.addAttribute("user", user);
        return "edit-user";
    }

    // Handle update
    @PostMapping("/update/{email}")
    public String updateUser(@PathVariable String email, @ModelAttribute User updatedUser) {
        User user = repo.findById(email).orElseThrow();
        user.setUsername(updatedUser.getUsername());
        user.setPassword(updatedUser.getPassword());
        repo.save(user);
        return "redirect:/users/list";
    }

    // Delete user
    @PostMapping ("/delete/{email}")
    public String deleteUser(@PathVariable String email) {
        repo.deleteById(email);
        return "redirect:/users/list";
    }

}
