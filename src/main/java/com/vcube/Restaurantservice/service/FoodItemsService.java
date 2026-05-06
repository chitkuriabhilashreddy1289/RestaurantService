package com.vcube.Restaurantservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.Restaurantservice.Repo.FoodItemsRepo;
import com.vcube.Restaurantservice.model.FoodItems;
@Service
public class FoodItemsService {
	@Autowired
    FoodItemsRepo fooditemsRepo;
	
	 public FoodItems addFoodItems(FoodItems fi) {
	    	return fooditemsRepo.save(fi);
	    }
	    
	    public List<FoodItems> findFoodItemslits(Integer restaurant_id){
	    	return fooditemsRepo.findByRestaurantId(restaurant_id);
	    }
}
