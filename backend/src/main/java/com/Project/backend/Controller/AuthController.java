package com.Project.backend.Controller;

import com.Project.backend.Model.User;
import com.Project.backend.Service.UserService;
import com.Project.backend.util.Jwt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"}, allowCredentials = "true")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User savedUser = userService.register(user);

            Map<String, Object> response = new HashMap<>();
            response.put("id", savedUser.getId());
            response.put("username", savedUser.getUsername());
            response.put("name", savedUser.getName());

            boolean isAdmin = savedUser.getEmail().toLowerCase().contains("@admin");
            response.put("isAdmin", isAdmin);

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        if (username == null || password == null) {
            return ResponseEntity.badRequest().body("Missing username or password");
        }

        User user = userService.authenticate(username, password);
        if (user == null) {
            return ResponseEntity.badRequest().body("Invalid username or password");
        }

        String token = Jwt.generateToken(user.getUsername(), user.getId());
        boolean isAdmin = user.getEmail().toLowerCase().contains("@admin");
        LoginResponse result = new LoginResponse(token, user.getName(), user.getUsername(), user.getId(), isAdmin);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/me/{id}")
    public ResponseEntity<?> me(@PathVariable String id) {
        User user = userService.findById(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        // remove password before returning
        user.setPassword(null);
        return ResponseEntity.ok(user);
    }

    public static class LoginResponse {
        private String token;
        private String name;
        private String username;
        private String userId;
        private boolean isAdmin;

        public LoginResponse(String token, String name, String username, String userId, boolean isAdmin) {
            this.token = token;
            this.name = name;
            this.username = username;
            this.userId = userId;
            this.isAdmin = isAdmin;
        }

        public String getToken() {
            return token;
        }

        public String getName() {
            return name;
        }

        public String getUsername() {
            return username;
        }

        public String getUserId() {
            return userId;
        }

        public boolean getIsAdmin() {
            return isAdmin;
        }
    }
}