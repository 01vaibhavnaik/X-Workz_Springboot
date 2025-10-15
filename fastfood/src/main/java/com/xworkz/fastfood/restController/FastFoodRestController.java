package com.xworkz.fastfood.restController;

import com.xworkz.fastfood.entity.FoodDTO;
import com.xworkz.fastfood.service.FastFoodService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fastfood")
public class FastFoodRestController {

    private final FastFoodService fastFoodService;

    public FastFoodRestController(FastFoodService fastFoodService){
        this.fastFoodService=fastFoodService;

    }

    @PostMapping("savefastfood")
    public String save(@RequestBody FoodDTO dto){
        String result=fastFoodService.addFood(dto);

        return "Food saved successfully!";
    }

    @GetMapping("/get")
    public String get(@RequestParam int id){

        System.out.println("Id is: "+id);
        String info=fastFoodService.getById(id);

        return info.toString();
        }


}
