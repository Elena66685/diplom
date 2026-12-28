package com.example.Go_Fit.service;

import com.example.Go_Fit.config.JwtService;
import com.example.Go_Fit.entity.UserData;
import com.example.Go_Fit.repository.UserDataRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserDataRepository userDataRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserDataRepository userDataRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userDataRepository = userDataRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // Регистрация нового пользователя
    public void register(String name, String email, String password) {
        if (userDataRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Пользователь с таким email уже существует");
        }

        UserData user = new UserData();
        user.setName(name);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setVerification(false);

        userDataRepository.save(user);
    }

    // Вход пользователя
    public String login(String email, String password) {
        UserData user = userDataRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new RuntimeException("Неверный пароль");
        }

        return jwtService.generateToken(user.getEmail());
    }
}
