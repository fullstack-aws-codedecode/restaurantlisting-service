package com.learn.microservice.restaurantlisting.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.microservice.restaurantlisting.dto.RestaurantDTO;
import com.learn.microservice.restaurantlisting.service.RestaurantService;

@RestController
@RequestMapping("/restaurant")
//@CrossOrigin
public class RestaurantController {
	
	@Autowired
	RestaurantService restaurantService;
	
	@GetMapping("/fetchAllRestaurants")
	public ResponseEntity<List<RestaurantDTO>> getAllRestaurants(){
		List<RestaurantDTO> allRestaurants =  restaurantService.findAllRestautants();
		return new ResponseEntity<>(allRestaurants, HttpStatus.OK);
	}
	
	@GetMapping("/fetchById/{id}")
	public ResponseEntity<RestaurantDTO> getRestaurant(@PathVariable Integer id){
		return restaurantService.findRestaurantById(id);
	}   
	
	@PostMapping("/addRestaurant")
	public ResponseEntity<RestaurantDTO> addRestaurant(@RequestBody RestaurantDTO restaurantDTO){
		RestaurantDTO   restaurantAdded =   restaurantService.addRestaurantInDB(restaurantDTO);
		return new ResponseEntity<>(restaurantAdded, HttpStatus.CREATED) ;
	}

}
