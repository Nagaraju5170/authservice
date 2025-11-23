package com.app.authservice.controller;

import com.app.authservice.dto.LoginRequest;
import com.app.authservice.dto.LoginResponse;
import com.app.authservice.entity.User;
import com.app.authservice.service.AuthService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    AuthService authService;

    @PostMapping("/signUp")
    public ResponseEntity<LoginResponse> signIn(@RequestBody LoginRequest loginRequest) {
        User user = new User();
        BeanUtils.copyProperties(loginRequest, user);
        User savedUser = authService.signUp(user);
        LoginResponse response = new LoginResponse();
        response.setMessage("User created successfully");
        response.setUserName(savedUser.getUserName());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> logIn(@RequestBody LoginRequest loginRequest) {
        String token = authService.logIn(loginRequest.getUserName(), loginRequest.getPassword());

        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setUserName(loginRequest.getUserName());

        return ResponseEntity.ok(response);
    }
}
