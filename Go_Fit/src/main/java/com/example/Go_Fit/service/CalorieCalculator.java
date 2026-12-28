package com.example.Go_Fit.service;

import com.example.Go_Fit.entity.UserData;
import org.springframework.stereotype.Service;

@Service
public class CalorieCalculator {

    // Метод принимает пользователя и возвращает суточную норму калорий
    public int calculate(UserData user) {
        double weight = user.getWeight();
        double height = user.getHeight();
        int age = user.getAge();

        // Пол floorId == 1 — мужской, иначе женский
        boolean male = user.getFloorId() != null && user.getFloorId() == 1;

        // Базовый обмен веществ (BMR) по формуле Миффлина — Сан Жеора
        double bmr;
        if (male) {
            bmr = 10 * weight + 6.25 * height - 5 * age + 5;
        } else {
            bmr = 10 * weight + 6.25 * height - 5 * age - 161;
        }

        // активность по умолчанию 1.2 (низкий уровень)
        // activityId 1 — низкий, 2 — средний, 3 — высокий
        double activityFactor = 1.2;
        if (user.getActivityId() != null) {
            switch (user.getActivityId()) {
                case 1 -> activityFactor = 1.2;
                case 2 -> activityFactor = 1.55;
                case 3 -> activityFactor = 1.725;
            }
        }

        // Суточная норма с учетом активности
        double norm = bmr * activityFactor;

        // Корректировка по цели taskId 1 — похудение (−20 %), 2 — набор (+10 %), 3 — поддержание (без изменений)
        if (user.getTaskId() != null) {
            switch (user.getTaskId()) {
                case 1 -> norm *= 0.8;
                case 2 -> norm *= 1.1;
                case 3 -> norm *= 1.0;
            }
        }

        // Округляем до целого и возвращаем
        return (int) Math.round(norm);
    }
}
