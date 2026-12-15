package com.example.SmartFoodOrdering;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary
@Lazy
public class NonVegFoodService implements FoodService {


    @Override
    public String getFoodDetails() {
        return "Non Veg Food Service";
    }
}
