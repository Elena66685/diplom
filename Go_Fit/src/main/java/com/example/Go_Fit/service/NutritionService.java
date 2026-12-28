package com.example.Go_Fit.service;

import com.example.Go_Fit.dto.NutritionRequest;
import com.example.Go_Fit.entity.Nutrition;
import com.example.Go_Fit.entity.UserData;
import com.example.Go_Fit.repository.NutritionRepository;
import com.example.Go_Fit.repository.UserDataRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class NutritionService {
    private final NutritionRepository nutritionRepository;
    private final UserDataRepository userDataRepository;

    public NutritionService(UserDataRepository userDataRepository, NutritionRepository nutritionRepository){
        this.nutritionRepository = nutritionRepository;
        this.userDataRepository = userDataRepository;
    }

    private UserData getCurrentUser(Authentication authentication){
        String email = authentication.getName();
        return userDataRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден " + email));
    }

    public Nutrition add(NutritionRequest request, Authentication authentication){
        if (request.getProduct() == null || request.getWeight() == null || request.getCalories100() == null
                || request.getSquirrels() == null || request.getFats() == null || request.getCarbohydrates() == null
                || request.getMealType() == null) {
            throw new RuntimeException("Заполните все обязательные поля записи");
        }

        UserData userData = getCurrentUser(authentication);
        Nutrition nutrition = new Nutrition();
        nutrition.setProduct(request.getProduct());
        nutrition.setWeight(request.getWeight());
        nutrition.setCalories100(request.getCalories100());
        nutrition.setSquirrels(request.getSquirrels() * request.getWeight() / 100.0);
        nutrition.setFats(request.getFats() * request.getWeight() / 100.0);
        nutrition.setCarbohydrates(request.getCarbohydrates() * request.getWeight() / 100.0);
        if (request.getDate() != null) nutrition.setDate(request.getDate());
        else nutrition.setDate(LocalDate.now());
        nutrition.setUserData(userData);
        nutrition.setMealType(request.getMealType());
        nutrition.setTotalCalories(request.getCalories100() * request.getWeight() / 100);

        return nutritionRepository.save(nutrition);
    }

    public List<Nutrition> getByDate(LocalDate date, Authentication authentication) {
        UserData userData = getCurrentUser(authentication);
        if (date == null) date = LocalDate.now();
        return nutritionRepository.findByUserDataIdAndDateOrderByMealTypeAsc(userData.getId(), date);
    }

    public void delete(Integer id, Authentication authentication){
        UserData userData = getCurrentUser(authentication);
        Nutrition nutrition = nutritionRepository.findById(id).orElseThrow(() -> new RuntimeException("Запись не найдена"));
        if(!nutrition.getUserData().getId().equals(userData.getId())) {
            throw new RuntimeException("Нет доступа к этой записи");
        }
        nutritionRepository.delete(nutrition);
    }

}
