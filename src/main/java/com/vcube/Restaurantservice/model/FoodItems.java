package com.vcube.Restaurantservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class FoodItems {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Integer id;
	String itemname;
	Double price;
	@ManyToOne
	@JoinColumn(name="restaurant_id",referencedColumnName="id")
	private Restaurant restaurant;
	
}
