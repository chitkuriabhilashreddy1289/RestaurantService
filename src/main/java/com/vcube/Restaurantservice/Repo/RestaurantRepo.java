package com.vcube.Restaurantservice.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.Restaurantservice.model.Restaurant;

public interface RestaurantRepo extends JpaRepository<Restaurant,Integer>{

}
