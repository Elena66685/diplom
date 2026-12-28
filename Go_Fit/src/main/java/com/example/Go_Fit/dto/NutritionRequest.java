package com.example.Go_Fit.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class NutritionRequest {

    private String product;
    private Integer weight;
    private Integer calories100;
    private Double squirrels;
    private Double fats;
    private Double carbohydrates;
    private String mealType;
    private LocalDate date;
}
