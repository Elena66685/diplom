package com.example.Go_Fit.service;

import com.example.Go_Fit.entity.UserData;
import com.example.Go_Fit.repository.UserDataRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserDataRepository userDataRepository;

    public CustomUserDetailsService(UserDataRepository userDataRepository){
        this.userDataRepository = userDataRepository;
    }

    // Метод вызывается Spring Security при проверке токена
    @Override
    public UserDetails loadUserByUsername(String email) {
        UserData user = userDataRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден " + email));


        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPasswordHash())
                .authorities(Collections.emptyList())
                .build();
    }

}