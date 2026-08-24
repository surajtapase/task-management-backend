package com.taskmanagement.auth;
import com.taskmanagement.config.JwtService; import com.taskmanagement.user.*; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*; import java.util.*;
import static com.taskmanagement.auth.AuthDtos.*;
@RestController @RequestMapping("/api/auth") public class AuthController {
 private final UserRepository users; private final PasswordEncoder passwords; private final JwtService jwt; public AuthController(UserRepository users,PasswordEncoder passwords,JwtService jwt){this.users=users;this.passwords=passwords;this.jwt=jwt;}
 @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED) AuthResponse register(@Valid @RequestBody RegisterRequest r){if(users.existsByEmailIgnoreCase(r.email()))throw new IllegalArgumentException("Email is already registered");User u=users.save(new User(r.email().trim().toLowerCase(),passwords.encode(r.password()),r.name().trim()));return response(u);}
 @PostMapping("/login") AuthResponse login(@Valid @RequestBody LoginRequest r){User u=users.findByEmailIgnoreCase(r.email()).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));if(!passwords.matches(r.password(),u.getPassword()))throw new IllegalArgumentException("Invalid email or password");return response(u);}
 private AuthResponse response(User u){return new AuthResponse(jwt.create(u.getEmail()),"Bearer",new UserResponse(u.getId(),u.getName(),u.getEmail()));}
}
