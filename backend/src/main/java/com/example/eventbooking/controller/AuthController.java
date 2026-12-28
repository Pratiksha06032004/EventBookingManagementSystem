package com.example.eventbooking.controller;
import com.example.eventbooking.dto.*; 
import com.example.eventbooking.entity.AppUser; 
import com.example.eventbooking.repository.UserRepository; 
import com.example.eventbooking.security.JwtService; 
import jakarta.validation.Valid; 
import org.springframework.http.*; 
import org.springframework.security.crypto.password.PasswordEncoder; 
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") 
public class AuthController {
 private final UserRepository users;
 private final PasswordEncoder encoder;
 private final JwtService jwt;
 public AuthController(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 @PostMapping("/register") 
 public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest r)
 {
	 if(users.existsByEmail(r.email))return ResponseEntity.badRequest().body("Email already registered");
	 AppUser u=new AppUser();
	 u.setName(r.name);
	 u.setEmail(r.email);
	 u.setPassword(encoder.encode(r.password));
	 u.setRole("USER");users.save(u);
	 return ResponseEntity.ok(response(u));
}
 @PostMapping("/login") 
 public ResponseEntity<?> login(@Valid @RequestBody LoginRequest r)
 {
	 var u=users.findByEmail(r.email).orElse(null);
	 if(u==null||!encoder.matches(r.password,u.getPassword()))
		 return ResponseEntity.status(401).body("Invalid email or password");
	 	return ResponseEntity.ok(response(u));
  }
 private AuthResponse response(AppUser u)
 {
	 return new AuthResponse(jwt.generate(u.getEmail()),u.getId(),u.getName(),u.getEmail(),u.getRole());}
}
