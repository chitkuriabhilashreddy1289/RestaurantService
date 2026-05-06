package com.vcube.Restaurantservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Restaurantservice.model.Restaurant;
import com.vcube.Restaurantservice.service.RestaurantService;

@Controller
@RestController
@RequestMapping("api/v1/restaurant")
public class RestaurantController {
	@Autowired
	RestaurantService restaurantService;
	
	
	@PostMapping("/addRestaurant")
     Restaurant addRestaurant(@RequestBody Restaurant restaurant) {
    	 return restaurantService.createRestaurant(restaurant);
     }
	@GetMapping("/findRestaurant/{id}")
	 Restaurant findRestaurant(@PathVariable Integer id){
		return restaurantService.findRestaurant(id);
		
	}
	
}
