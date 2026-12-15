package com.example.SmartFoodOrdering;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class FoodRecommendationService {


    FoodService FoodService;

    public void setFoodservice( @Qualifier("VegFoodService") FoodService FoodService){
        this.FoodService= FoodService;

    }
    public String getRecommendation(){
     return FoodService.getFoodDetails();
    }








}
