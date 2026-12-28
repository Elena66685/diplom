package com.example.Go_Fit.controller;

import com.example.Go_Fit.service.CalorieCalculator;
import com.example.Go_Fit.dto.ProfileUpdateRequest;
import com.example.Go_Fit.entity.UserData;
import com.example.Go_Fit.repository.UserDataRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserDataRepository userDataRepository;
    private final CalorieCalculator calorieCalculator;

    public UserController(UserDataRepository userDataRepository, CalorieCalculator calorieCalculator) {
        this.userDataRepository = userDataRepository;
        this.calorieCalculator = calorieCalculator;
    }


    //возвращает профиль текущего пользователя
    @GetMapping("/profile")
    public UserData getProfile(Authentication authentication) {
        String email = authentication.getName();
        return userDataRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
    }

    //обновление профиля (частичное или полное)
    @PutMapping("/profile")
    public UserData updateProfile(Authentication authentication, @RequestBody ProfileUpdateRequest request){
        String email = authentication.getName();
        UserData userData = userDataRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        if (request.getName() != null) userData.setName(request.getName());
        if (request.getAge() != null) userData.setAge(request.getAge());
        if (request.getWeight() != null) userData.setWeight(request.getWeight());
        if (request.getHeight() != null) userData.setHeight(request.getHeight());
        if (request.getFloorId() != null) userData.setFloorId(request.getFloorId());
        if (request.getTaskId() != null) userData.setTaskId(request.getTaskId());
        if (request.getActivityId() != null) userData.setActivityId(request.getActivityId());

        if (Boolean.FALSE.equals(userData.getVerification()))
        {
            if (userData.getAge() == null || userData.getWeight() == null || userData.getHeight() == null
            || userData.getFloorId() == null || userData.getTaskId() == null || userData.getActivityId() == null)
            {
                throw new RuntimeException("Для завершения профиля заполните все поля");

            }
        }

        if (userData.getAge() != null && userData.getWeight() != null && userData.getHeight() != null)
        {
            userData.setCalorieNorm(calorieCalculator.calculate(userData));
            userData.setVerification(true);
        }

        return userDataRepository.save(userData);
    }
}
