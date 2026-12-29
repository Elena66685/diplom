package com.example.Go_Fit.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FoodBaseProduct {

    @JsonAlias("product_name")
    private String productName;

    @JsonAlias("brand")
    private String brand;

    @JsonAlias("energy_kcal_100g")
    private Double energyKcal100g;

    @JsonAlias("proteins_100g")
    private Double proteins100g;

    @JsonAlias("fat_100g")
    private Double fat100g;

    @JsonAlias("carbohydrates_100g")
    private Double carbohydrates100g;

    @JsonAlias("code")
    private String code;
}