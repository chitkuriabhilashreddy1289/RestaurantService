package com.vcube.Restaurantservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Restaurantservice.model.FoodItems;
import com.vcube.Restaurantservice.service.FoodItemsService;
@Controller
@RestController
@RequestMapping("api/v1/foodItems")
public class FoodItemsController {
	@Autowired
	FoodItemsService foodItemsService;
	@PostMapping("/addfoodItems")
	FoodItems addFoodItems(@RequestBody FoodItems fooditems){
		return foodItemsService.addFoodItems(fooditems);
	}
	@GetMapping("/getFoodItems/{id}")
	List<FoodItems> getFoodItems(@PathVariable Integer id){
		return foodItemsService.findFoodItemslits(id);
		
	}
}
