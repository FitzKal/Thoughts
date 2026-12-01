package com.idk.hobby.controller;

import com.idk.hobby.models.LoginRequestDTO;
import com.idk.hobby.models.LoginResponseDTO;
import com.idk.hobby.models.RegisterUserDTO;
import com.idk.hobby.services.AuthenticationService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/thoughts/auth")
@AllArgsConstructor
public class AuthenticationController {
    private AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> loginUser(@RequestBody LoginRequestDTO loginRequestDTO){
        return ResponseEntity.ok(authenticationService.loginUser(loginRequestDTO));
    }

    @PostMapping("/register")
    public ResponseEntity<LoginResponseDTO> registerUser(@RequestBody RegisterUserDTO registerUserDTO){
        return ResponseEntity.ok(authenticationService.registerUser(registerUserDTO));
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logoutUser(HttpServletRequest request){
        return ResponseEntity.ok(authenticationService.logout(request));
    }
}
