package com.example.Go_Fit.service;

import com.example.Go_Fit.dto.FoodBaseProduct;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class FoodBaseClient {

    // Клиент для HTTP-запросов к FoodBase (базовый адрес сайта)
    private final RestClient restClient = RestClient.create("https://food-bd.com");

    // Кэш: поисковый запрос > список найденных продуктов
    private final Map<String, List<FoodBaseProduct>> cache = new ConcurrentHashMap<>();

    // Поиск продуктов по названию
    public List<FoodBaseProduct> search(String query) {
        // Если запрос пустой — сразу возвращаем пустой список, не дергаем API
        if (query == null || query.isBlank()) {
            return Collections.emptyList();
        }

        String key = query.toLowerCase().trim();

        // Если уже искали этот запрос — берем из кэша, не дергаем API
        if (cache.containsKey(key)) {
            return cache.get(key);
        }

        try {
            // GET /demo/search/name?q=<query>
            FoodBaseProduct[] response = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/demo/search/name")
                            .queryParam("q", query)
                            .build())
                    .retrieve()
                    .body(FoodBaseProduct[].class);

            // Массив в список (если ответ null — пустой список)
            List<FoodBaseProduct> products = response != null
                    ? Arrays.asList(response)
                    : Collections.emptyList();

            // Сохраняем в кэш
            cache.put(key, products);
            return products;

        } catch (Exception e) {
            // Если FoodBase недоступен, лимит превышен или ошибка ответа —
            // логируем и возвращаем пустой список
            System.out.println("FoodBase error: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}