package ua.stu.tpp.lab3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Base64;

@Controller
public class AuthController {

    @Autowired private JdbcTemplate jdbcTemplate;

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register"; // Повертає register.html (якщо ти його створив раніше)
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username, 
                               @RequestParam String password, 
                               Model model) {
        // Перевірка на дублікат
        Integer count = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE username = ?", Integer.class, username);
        
        if (count != null && count > 0) {
            model.addAttribute("error", "Такий логін вже зайнятий!");
            return "register";
        }

        String encodedPassword = Base64.getEncoder().encodeToString(password.getBytes());
        jdbcTemplate.update("INSERT INTO users (username, password, role) VALUES (?, ?, ?)",
            username, encodedPassword, "ROLE_USER");

        return "redirect:/login";
    }
}
