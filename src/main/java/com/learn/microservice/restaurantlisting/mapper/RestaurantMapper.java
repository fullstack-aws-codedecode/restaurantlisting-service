package com.learn.microservice.restaurantlisting.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.learn.microservice.restaurantlisting.dto.RestaurantDTO;
import com.learn.microservice.restaurantlisting.entity.Restaurant;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RestaurantMapper {
	
	Restaurant mapRestaurantDTOToResaurant(RestaurantDTO restaurantDTO);
	
	RestaurantDTO mapRestaurantToRestaurantDTO(Restaurant restaurant);
}
