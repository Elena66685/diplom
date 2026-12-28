package com.example.Go_Fit.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "nutrition")
public class Nutrition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50)
    private String product;

    @Column(nullable = false)
    private Integer weight;

    @Column(name = "calories_100", nullable = false)
    private Integer calories100;

    @Column(name = "total_calories", nullable = false)
    private Integer totalCalories;

    @Column(nullable = false, columnDefinition = "numeric")
    private Double squirrels;

    @Column(nullable = false, columnDefinition = "numeric")
    private Double fats;

    @Column(nullable = false, columnDefinition = "numeric")
    private Double carbohydrates;

    @Column(nullable = false)
    private LocalDate date;

    // Ссылка на пользователя (в базе колонка user_data_nutrition_id)
    @ManyToOne
    @JoinColumn(name = "user_data_nutrition_id", nullable = false)
    private UserData userData;


    @Column(name = "meal_type", nullable = false, length = 20)
    private String mealType;




}
