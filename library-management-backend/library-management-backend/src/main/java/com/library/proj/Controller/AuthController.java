package com.library.proj.Controller;

import com.library.proj.Entity.User;
import com.library.proj.Error.ExceptionFound;
import com.library.proj.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    // User registration
    @PostMapping("/register")
    public User register(@RequestBody User user) throws ExceptionFound {
        user.setRole("USER");
        return userService.registerUser(user);
    }

    // Login for user/admin
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> payload) throws ExceptionFound {
        String email = payload.get("email");
        String password = payload.get("password");
        User user = userService.login(email, password);

        Map<String, Object> res = new HashMap<String, Object>();
        res.put("id", user.getId());
        res.put("name", user.getName());
        res.put("email", user.getEmail());
        res.put("role", user.getRole());
        res.put("message", "Login successful");
        return res;
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.findAllUsers();
    }
}
