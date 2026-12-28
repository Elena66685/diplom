package com.example.Go_Fit.repository;

import com.example.Go_Fit.entity.Nutrition;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface NutritionRepository extends JpaRepository<Nutrition, Integer> {
    List<Nutrition> findByUserDataIdAndDateOrderByMealTypeAsc(UUID userId, LocalDate date);
    List<Nutrition> findByUserDataId(UUID userId);
}
