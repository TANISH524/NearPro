package com.NearPro.NearPro.auth;

import com.NearPro.NearPro.entity.User;
import com.NearPro.NearPro.repository.UserRepository;
import com.NearPro.NearPro.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    UserRepository userRepo;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // Register
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        userRepo.save(user);
        return "User registered successfully!";
    }

    // Login
    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {
        User user = userRepo.findByEmail(request.getEmail());
        if (user != null && encoder.matches(
                request.getPassword(), user.getPassword())) {
            return jwtUtil.generateToken(user.getEmail());
        }
        return "Invalid credentials!";
    }
}
