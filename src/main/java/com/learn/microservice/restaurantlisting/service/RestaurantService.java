package com.learn.microservice.restaurantlisting.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import com.learn.microservice.restaurantlisting.dto.RestaurantDTO;
import com.learn.microservice.restaurantlisting.entity.Restaurant;
import com.learn.microservice.restaurantlisting.mapper.RestaurantMapper;
import com.learn.microservice.restaurantlisting.repo.RestaurantRepo;

@Service
public class RestaurantService {

	// 1. Declare the mapper field
    private final RestaurantMapper restaurantMapper;
    
    // 2. Inject it via constructor (Spring's recommended way)
    @Autowired // @Autowired is optional in modern Spring
    public RestaurantService(RestaurantMapper restaurantMapper) {
        this.restaurantMapper = restaurantMapper;
    }
    
	@Autowired
	RestaurantRepo restaurantRepo;
	
	public List<RestaurantDTO> findAllRestautants(){
		List<Restaurant> restaurants = restaurantRepo.findAll();
		List<RestaurantDTO> restaurantDTOList = restaurants.stream()
				.map(restaurant -> restaurantMapper.mapRestaurantToRestaurantDTO(restaurant))
				.collect(Collectors.toList());
		return restaurantDTOList;
	}
	
	public ResponseEntity<RestaurantDTO> findRestaurantById(Integer id) {
		Optional<Restaurant> restaurant = restaurantRepo.findById(id);
		if(restaurant.isPresent()) {
			return new ResponseEntity<>(
						restaurantMapper.mapRestaurantToRestaurantDTO(restaurant.get()), 
						HttpStatus.OK);
		}else {
			return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
		}
	}
	
	public RestaurantDTO addRestaurantInDB(RestaurantDTO restaurantDTO) {
		Restaurant savedRestaurant=restaurantRepo.save(restaurantMapper.mapRestaurantDTOToResaurant(restaurantDTO));
		return restaurantMapper.mapRestaurantToRestaurantDTO(savedRestaurant);
	}
}
