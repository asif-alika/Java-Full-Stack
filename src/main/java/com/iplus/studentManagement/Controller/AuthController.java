package com.iplus.studentManagement.Controller;

import com.iplus.studentManagement.entity.UserEntity;
import com.iplus.studentManagement.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    // ✅ Show login page
    @GetMapping("/login")
    public String loginPage() {
        return "login";  // looks for login.html in templates
    }

    // ✅ Show signup page
    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("user", new UserEntity()); // gives Thymeleaf an empty user object
        return "signup";  // looks for signup.html in templates
    }

    // ✅ Handle signup form submission
    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") UserEntity user, Model model) {
        try {
            authService.signup(user);
            // success → go to login page
            return "redirect:/login";
        } catch (RuntimeException ex) {
            // failure → stay on signup page with error
            model.addAttribute("errorMessage", ex.getMessage());
            return "signup";
        }
    }
}
