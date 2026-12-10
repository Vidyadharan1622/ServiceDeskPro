package com.servicedeskpro.controller;
import com.servicedeskpro.model.*; import com.servicedeskpro.repository.UserRepository; import com.servicedeskpro.security.JwtService; import jakarta.validation.Valid; import jakarta.validation.constraints.*; import org.springframework.http.*; import org.springframework.security.authentication.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") public class AuthController {
 public record Register(@NotBlank String name,@Email @NotBlank String email,@Size(min=8,max=72) String password){} public record Login(@Email @NotBlank String email,@NotBlank String password){} public record AuthResult(String token,String tokenType,Long userId,String name,String email,String role){}
 private final UserRepository users;private final PasswordEncoder encoder;private final AuthenticationManager manager;private final JwtService jwt;
 public AuthController(UserRepository u,PasswordEncoder e,AuthenticationManager m,JwtService j){users=u;encoder=e;manager=m;jwt=j;}
 @PostMapping("/register") ResponseEntity<AuthResult> register(@Valid @RequestBody Register r){String email=r.email().toLowerCase();if(users.existsByEmail(email))throw new IllegalArgumentException("Email already registered");AppUser u=users.save(new AppUser(r.name(),email,encoder.encode(r.password()),Role.EMPLOYEE));return ResponseEntity.status(HttpStatus.CREATED).body(result(u));}
 @PostMapping("/login") AuthResult login(@Valid @RequestBody Login r){manager.authenticate(new UsernamePasswordAuthenticationToken(r.email().toLowerCase(),r.password()));return result(users.findByEmail(r.email().toLowerCase()).orElseThrow());}
 private AuthResult result(AppUser u){return new AuthResult(jwt.generate(u.getEmail()),"Bearer",u.getId(),u.getName(),u.getEmail(),u.getRole().name());}
}
