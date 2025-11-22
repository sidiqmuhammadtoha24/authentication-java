package com.demo.authentication.controller;

import com.demo.authentication.response.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/get-user")
    public ResponseEntity<UserResponse> getUser(Authentication authentication){
        String userEmail = authentication.getName();
        return ResponseEntity.ok(new UserResponse(userEmail));
    }
}
