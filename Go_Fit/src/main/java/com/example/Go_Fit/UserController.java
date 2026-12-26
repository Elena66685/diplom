package com.example.Go_Fit;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserDataRepository userDataRepository;

    public UserController(UserDataRepository userDataRepository) {
        this.userDataRepository = userDataRepository;
    }

    //возвращает профиль текущего пользователя
    @GetMapping("/profile")
    public UserData getProfile(Authentication authentication) {
        String email = authentication.getName();
        return userDataRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
    }
}
