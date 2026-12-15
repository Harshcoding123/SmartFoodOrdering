package com.example.SmartFoodOrdering;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FoodController {
    @Autowired
   private FoodService defaultFoodService;

    @Autowired
    @Qualifier("nonVegFoodService")
    private FoodService nonVegFoodService;

    @Autowired
    @Qualifier("vegFoodService")
    private FoodService VegFoodService;



    @Autowired
    private FoodRecommendationService recommendationService;



    @GetMapping("/food/default")
    public String getDefaultFood(){
        return defaultFoodService.getFoodDetails();
    }

    @GetMapping("/food/veg")
    public String getVegFood() {
        return VegFoodService.getFoodDetails();
    }
    @GetMapping("/food/nonveg")
    public String getNonVegFood() {
        return nonVegFoodService.getFoodDetails();
    }

    @GetMapping("/food/recommendation")
    public String getRecommendation() {
        return recommendationService.getRecommendation();
    }



}
