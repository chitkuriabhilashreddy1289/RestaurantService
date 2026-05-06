package com.vcube.Restaurantservice.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.Restaurantservice.model.FoodItems;

public interface FoodItemsRepo extends JpaRepository<FoodItems,Integer>{
	
	public List<FoodItems>findByRestaurantId(Integer restaurantId);

}
