package com.example.alumni_management_system.controller;


import com.example.alumni_management_system.config.JwtUtils;
import com.example.alumni_management_system.entity.Alumni;
import com.example.alumni_management_system.repository.AlumniRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private AlumniRepository alumniRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtils jwtUtils;

    static class LoginRequest {
        public String email;
        public String password;
    }

    static class RegisterRequest {
        public String firstName;
        public String lastName;
        public String email;
        public Integer graduationYear;
        public String department;
        public String currentEmployer;
        public String contactNumber;
        public String password;
        public String confirmPassword;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.email, req.password));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);
        Alumni alumni = alumniRepository.findByEmail(req.email).orElseThrow();
        Map<String, Object> response = new HashMap<>();
        response.put("token", jwt);
        response.put("id", alumni.getAlumniId());
        response.put("email", alumni.getEmail());
        response.put("role", alumni.getRole());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (alumniRepository.existsByEmail(req.email)) {
            return ResponseEntity.badRequest().body("Email already in use");
        }
        if (!req.password.equals(req.confirmPassword)) {
            return ResponseEntity.badRequest().body("Passwords do not match");
        }
        Alumni alumni = new Alumni();
        alumni.setFirstName(req.firstName);
        alumni.setLastName(req.lastName);
        alumni.setEmail(req.email);
        alumni.setGraduationYear(req.graduationYear);
        alumni.setDepartment(req.department);
        alumni.setCurrentEmployer(req.currentEmployer);
        alumni.setContactNumber(req.contactNumber);
        alumni.setPassword(passwordEncoder.encode(req.password));
        alumni.setRole("ALUMNI");
        alumniRepository.save(alumni);
        return ResponseEntity.ok("Alumni registered successfully");
    }
}
