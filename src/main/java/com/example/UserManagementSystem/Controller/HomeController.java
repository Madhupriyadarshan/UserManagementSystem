package com.example.UserManagementSystem.Controller;

import com.example.UserManagementSystem.entity.User;
import com.example.UserManagementSystem.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
public class HomeController {

    @Autowired
    private UserRepository repo;

    @GetMapping("/")
    public String loginPage() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "index";
    }


    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            Model model, HttpSession session) {

        User user = repo.findById(email).orElse(null);

        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("loggedUser", user);
            return "home"; // ✅ new page
        }

        model.addAttribute("msg", "Invalid Email or Password!");
        return "index";
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/"; // 🔒 Not logged in → Login page
        }

        model.addAttribute("username", loggedUser.getUsername());
        return "home";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String saveUser(User user, Model model) {

        repo.save(user);
        model.addAttribute("msg", "Registration Successful ✅");

        return "index";
    }
    @GetMapping("/users")
    public String showUsers(Model model, HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/"; // 🔒 Protected
        }

        model.addAttribute("users", repo.findAll());
        model.addAttribute("username", loggedUser.getUsername());
        return "users";
    }
}
