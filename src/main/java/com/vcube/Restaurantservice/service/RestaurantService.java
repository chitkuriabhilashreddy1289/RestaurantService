package com.vcube.Restaurantservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.Restaurantservice.Repo.RestaurantRepo;
import com.vcube.Restaurantservice.model.Restaurant;

@Service
public class RestaurantService {
    @Autowired
	RestaurantRepo restaurantRepo;
    
    public Restaurant createRestaurant(Restaurant restaurant) {
    	return restaurantRepo.save(restaurant);
    }
    
    public Restaurant findRestaurant(Integer id) {
		return restaurantRepo.findById(id).orElseThrow();
    }
    
   
}
