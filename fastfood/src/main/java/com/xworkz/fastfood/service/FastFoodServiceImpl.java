package com.xworkz.fastfood.service;

import com.xworkz.fastfood.entity.FoodDTO;
import com.xworkz.fastfood.entity.FoodEntity;
import com.xworkz.fastfood.repository.FastFoodRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FastFoodServiceImpl implements FastFoodService{

    private final FastFoodRepository fastFoodRepository;

    public FastFoodServiceImpl(FastFoodRepository fastFoodRepository){
        this.fastFoodRepository=fastFoodRepository;

    }

    @Override
    public String addFood(FoodDTO dto) {

        FoodEntity foodEntity=new FoodEntity();

        BeanUtils.copyProperties(dto,foodEntity);

        FoodEntity food=fastFoodRepository.save(foodEntity);
        return "Saved Successfully";
    }

    @Override
    public String getById(int id) {
        Optional<FoodEntity> entityOpt = fastFoodRepository.findById(id);

        if (entityOpt.isPresent()) {
            FoodEntity entity = entityOpt.get();
            return entity.toString();
        } else {
            return "Food item not found with id: " + id;
        }
    }
}
