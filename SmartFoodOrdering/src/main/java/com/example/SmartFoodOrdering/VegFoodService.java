package com.example.SmartFoodOrdering;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class VegFoodService implements FoodService{

    @Override
    public String getFoodDetails() {
        return "Veg Food Service";
    }
}
