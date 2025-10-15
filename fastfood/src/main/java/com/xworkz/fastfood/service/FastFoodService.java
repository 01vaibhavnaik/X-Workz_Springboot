package com.xworkz.fastfood.service;

import com.xworkz.fastfood.entity.FoodDTO;

public interface FastFoodService {
    String addFood(FoodDTO dto);
    String getById(int id);
}
