package com.xworkz.fastfood.repository;

import com.xworkz.fastfood.entity.FoodEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FastFoodRepository extends JpaRepository<FoodEntity,Integer> {

}
