package com.globalpuzzle.controller;

import com.globalpuzzle.entity.AppUser;
import com.globalpuzzle.repository.UserRepository;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository users; private final PasswordEncoder encoder;
    public AuthController(UserRepository users,PasswordEncoder encoder){this.users=users;this.encoder=encoder;}

    public record RegisterRequest(@NotBlank @Size(min=3,max=50) String username,
        @Email @NotBlank String email,@NotBlank @Size(min=8) String password){}

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @jakarta.validation.Valid RegisterRequest request) {
        if(users.existsByUsername(request.username()) || users.existsByEmail(request.email()))
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message","Username or email already exists"));
        AppUser user=users.save(new AppUser(request.username(),request.email(),encoder.encode(request.password())));
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id",user.getId(),"username",user.getUsername(),"message","Registration successful. Sign in using HTTP Basic."));
    }
    @GetMapping("/me")
    public Map<String,String> me(org.springframework.security.core.Authentication auth){return Map.of("username",auth.getName());}
}
