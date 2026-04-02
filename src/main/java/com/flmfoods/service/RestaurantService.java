package com.flmfoods.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.flmfoods.dto.OrderRequestDto;
import com.flmfoods.dto.OrderResponseDto;
import com.flmfoods.dto.RestaurantCreationResponse;
import com.flmfoods.dto.RestaurantRequestDto;
import com.flmfoods.dto.RestaurantResponseDto;

public interface RestaurantService {
	
	public RestaurantCreationResponse  addRestaurant(RestaurantRequestDto restaurantRequestDto);
	
	public RestaurantResponseDto getRestaurantById(long id);
	
	public List<RestaurantResponseDto> getAllRestaurants();
	
	public OrderResponseDto placeOrder(OrderRequestDto orderRequestDto);
	
	public ResponseEntity<OrderResponseDto> placeAnOrder(OrderRequestDto orderRequestDto);

}
