package com.example.Go_Fit.controller;

import com.example.Go_Fit.dto.FoodBaseProduct;
import com.example.Go_Fit.service.FoodBaseClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final FoodBaseClient foodBaseClient;

    public ProductController(FoodBaseClient foodBaseClient){
        this.foodBaseClient = foodBaseClient;
    }

    // GET /api/products/search?query=творог
    @GetMapping("/search")
    public List<FoodBaseProduct> getProduct(@RequestParam String query){
        return foodBaseClient.search(query);
    }
}
