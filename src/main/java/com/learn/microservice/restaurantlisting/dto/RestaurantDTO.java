package com.learn.microservice.restaurantlisting.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuppressWarnings("unused") // Add this line
public class RestaurantDTO {
	private int id;
	private String name;
	private String address;
	private String city;
	private String restaurantDescription;
}
