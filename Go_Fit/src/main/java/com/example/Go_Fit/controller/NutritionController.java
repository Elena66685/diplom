package com.example.Go_Fit.controller;

import com.example.Go_Fit.dto.NutritionRequest;
import com.example.Go_Fit.entity.Nutrition;
import com.example.Go_Fit.service.NutritionService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController // REST-контроллер: возвращает JSON
@RequestMapping("/api/nutrition") // Общий префикс для всех эндпоинтов дневника питания
public class NutritionController {
    private final NutritionService nutritionService;

    public NutritionController(NutritionService nutritionService){
        this.nutritionService = nutritionService;
    }

    //Добавление записи
    @PostMapping
    public Nutrition postNutrition(@RequestBody NutritionRequest request, Authentication authentication) {
        // @RequestBody — JSON из тела запроса превращается в DTO
        // Authentication — Spring подставляет текущего пользователя из SecurityContext
        return nutritionService.add(request, authentication);
    }

    //Список записей за дату
    @GetMapping
    public List<Nutrition> dateNutrition(Authentication authentication,
                                         @RequestParam(required = false) String date) {
        LocalDate localDate = (date != null) ? LocalDate.parse(date) : null;
        return nutritionService.getByDate(localDate, authentication);
    }

    //Удаление записи
    @DeleteMapping("/{id}")
    public void deleteNutrition(Authentication authentication, @PathVariable Integer id){
        nutritionService.delete(id, authentication);
    }
}
