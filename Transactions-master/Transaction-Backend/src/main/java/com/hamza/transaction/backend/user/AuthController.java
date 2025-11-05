package com.hamza.transaction.backend.user;

import com.hamza.transaction.backend.ExceptionHandling.AccountNotFoundException;
import com.hamza.transaction.backend.ExceptionHandling.DuplicateAccountException;
import com.hamza.transaction.backend.ExceptionHandling.InvalidRequestException;
import com.hamza.transaction.backend.user.dto.LoginRequest;
import com.hamza.transaction.backend.user.dto.LoginResponse;
import com.hamza.transaction.backend.user.dto.UserRequest;
import com.hamza.transaction.backend.user.jwt.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwt;

    public AuthController(UserRepository u, PasswordEncoder e, JwtUtil j){
        this.userRepository=u;
        this.encoder=e;
        this.jwt=j;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req) {
        var user = userRepository.findByUsername(req.getUsername())
                .orElseThrow(() -> new AccountNotFoundException("User not found"));
        if (!encoder.matches(req.getPassword(), user.getPassword()))
            throw new InvalidRequestException("Invalid credentials");
        String token = jwt.generateToken(user.getUsername(), user.getRoles());
        return ResponseEntity.ok(new LoginResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody UserRequest req) {
        if (userRepository.existsByUsername(req.getUsername()))
            throw new DuplicateAccountException("Username already taken");
        var u = new User(req.getUsername(), encoder.encode(req.getPassword()));
        userRepository.save(u);
        return ResponseEntity.status(201).build();
    }




}
