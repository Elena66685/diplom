package com.example.Go_Fit.controller;

import com.example.Go_Fit.service.AuthService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    //регистрация пользователя
    @PostMapping("/register")
    public String register(@RequestBody Map<String, String> body) {
        authService.register(
                body.get("name"),
                body.get("email"),
                body.get("password")
        );
        return "Пользователь успешно зарегистрирован";
    }

    //вход пользователя
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {
        String token = authService.login(
                body.get("email"),
                body.get("password")
        );
        return Map.of("token", token);
    }
}
