package com.myproject.controller;

import com.myproject.dto.SigninDTO;
import com.myproject.dto.SignupDTO;
import com.myproject.model.User;
import com.myproject.repository.UserRepository;
import com.myproject.util.JWTUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5175")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTUtils jwtUtils;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    
    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody SigninDTO signinDTO) {
        System.out.println("📥 Received Signin Request");
        System.out.println("👉 Username: " + signinDTO.getUserName());
        System.out.println("🔒 Password: " + signinDTO.getPassword());

        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(signinDTO.getUserName(), signinDTO.getPassword())
            );

            System.out.println("✅ Authentication successful");

            User user = userRepository.findByUsername(signinDTO.getUserName())
                    .orElseThrow(() -> new UsernameNotFoundException("User not found"));

            String token = jwtUtils.generateToken(user.getUsername());
            System.out.println("🎫 JWT Token generated: " + token);

            return ResponseEntity.ok(Map.of("token", token));
        } catch (BadCredentialsException e) {
            System.out.println("❌ Invalid credentials for user: " + signinDTO.getUserName());

            Map<String, String> response = new HashMap<>();
            response.put("message", "Invalid username or password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        } catch (Exception e) {
            System.out.println("🚨 Unexpected error during login:");
            e.printStackTrace();

            Map<String, String> response = new HashMap<>();
            response.put("message", "Access denied");
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
        }
    }

    

    @PostMapping("/signup")
    public ResponseEntity<Map<String, Object>> signup(@RequestBody SignupDTO signupDTO) {
        System.out.println("Received signup request for: " + signupDTO.getUsername());

        if (userRepository.existsByUsername(signupDTO.getUsername())) {
            System.out.println("Username already exists");
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Username already exists");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        User newUser = new User();
        newUser.setUsername(signupDTO.getUsername());
        newUser.setEmail(signupDTO.getEmail());
        newUser.setPassword(passwordEncoder.encode(signupDTO.getPassword()));
        newUser.setRole("STUDENT");

        userRepository.save(newUser);
        System.out.println("User registered: " + newUser.getUsername());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "User registered successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
