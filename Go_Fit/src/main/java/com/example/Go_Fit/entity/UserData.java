package com.example.Go_Fit.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Table(name = "user_data")
@Data
public class UserData {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, length = 50)
    public String name;

    @Column(nullable = false, unique = true, length = 50)
    private String email;

    @JsonIgnore
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    private Integer age;

    @Column(name = "weight", columnDefinition = "numeric")
    private Double weight;

    @Column(name = "height", columnDefinition = "numeric")
    private Double height;

    @Column(name = "floor_id")
    private Integer floorId;

    @Column(name = "activity_id")
    private Integer activityId;

    @Column(name = "task_id")
    private Integer taskId;

    @Column(nullable = false)
    private Boolean verification;

    @Column(name = "calorie_norm")
    private Integer calorieNorm;
}
