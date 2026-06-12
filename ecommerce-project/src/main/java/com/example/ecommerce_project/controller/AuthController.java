package com.example.ecommerce_project.controller;


import com.example.ecommerce_project.exceptions.CustomException;
import com.example.ecommerce_project.exceptions.CustomSqlException;
import com.example.ecommerce_project.exceptions.UnExceptedException;
import com.example.ecommerce_project.model.AuthResponse;
import com.example.ecommerce_project.model.AuthRequest;
import com.example.ecommerce_project.service.AuthService;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService=authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> Register(@RequestBody AuthRequest model, Locale locale) {
        try {
            return ResponseEntity.ok(authService.Register(model, locale));
        }catch (CustomException e) {
            throw new CustomException(e.getMessage());
        }catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        }catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> Login(@RequestBody AuthRequest model, Locale locale) {
        try {
            return ResponseEntity.ok(authService.Login(model, locale));
        }catch (CustomException e) {
            throw new CustomException(e.getMessage());
        }catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        }catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<AuthResponse> Logout(@RequestBody AuthRequest model, Locale locale) {
        try {
            return ResponseEntity.ok(authService.Logout(model, locale));
        }catch (CustomException e) {
            throw new CustomException(e.getMessage());
        }catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        }catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> Refresh(@RequestBody AuthRequest model, Locale locale) {
        try {
            return ResponseEntity.ok(authService.Refresh(model, locale));
        }catch (CustomException e) {
            throw new CustomException(e.getMessage());
        }catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        }catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }


}
