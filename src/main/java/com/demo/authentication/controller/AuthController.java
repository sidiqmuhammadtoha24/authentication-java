package com.demo.authentication.controller;

import com.demo.authentication.dto.LoginRequest;
import com.demo.authentication.dto.SignupRequest;
import com.demo.authentication.helper.JwtHelper;
import com.demo.authentication.response.LoginResponse;
import com.demo.authentication.response.RegisterResponse;
import com.demo.authentication.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final UserService userService;

    public AuthController(AuthenticationManager authenticationManager, UserService userService) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<RegisterResponse> signup(@Valid @RequestBody SignupRequest signupRequest){
        userService.signup(signupRequest);
//        return ResponseEntity.status(HttpStatus.CREATED).build();
        String token = JwtHelper.generateToken(signupRequest.email());

        return ResponseEntity.ok(new RegisterResponse(token, signupRequest.email()));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password())
        );

        String token = JwtHelper.generateToken(loginRequest.email());
        return ResponseEntity.ok(new LoginResponse(token, loginRequest.email()));
    }
}
