package com.example.Go_Fit;

import lombok.Data;

@Data
// DTO для обновления профиля
public class ProfileUpdateRequest {

    private String name;

    private Integer age;

    private Double weight;

    private Double height;

    private Integer floorId;

    private Integer activityId;

    private Integer taskId;
}