package com.flmfoods.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.flmfoods.builder.RestaurantBuilder;
import com.flmfoods.builder.RestaurantDTOBuilder;
import com.flmfoods.dto.OrderRequestDto;
import com.flmfoods.dto.OrderResponseDto;
import com.flmfoods.dto.RestaurantCreationResponse;
import com.flmfoods.dto.RestaurantRequestDto;
import com.flmfoods.dto.RestaurantResponseDto;
import com.flmfoods.exception.RestaurantIdNotFoundException;
import com.flmfoods.model.Restaurant;
import com.flmfoods.repository.RestaurantRepository;
import com.flmfoods.service.RestaurantService;

@Service
public class RestaurantServiceImpl implements RestaurantService {
	private final RestaurantRepository restaurantRepository;

	public final RestTemplate restTemplate;

	public RestaurantServiceImpl(RestaurantRepository restaurantRepository, RestTemplate restTemplate) {
		this.restaurantRepository = restaurantRepository;
		this.restTemplate = restTemplate;

	}

	@Override
	public RestaurantCreationResponse addRestaurant(RestaurantRequestDto restaurantRequestDto) {
		Restaurant restaurnat = RestaurantBuilder.buildRestaurantFromRestaurantDTO(restaurantRequestDto);
		Restaurant savedRestaurant = restaurantRepository.save(restaurnat);
		return new RestaurantCreationResponse(savedRestaurant.getRestaurantId(), savedRestaurant.getRestaurantName());

	}

	@Override
	public RestaurantResponseDto getRestaurantById(long id) {
		Restaurant restaurant = restaurantRepository.findById(id)
				.orElseThrow(() -> new RestaurantIdNotFoundException("No restaurant found with id : " + id));
		return RestaurantDTOBuilder.buildRestaurantDTOFromRestaurant(restaurant);
	}

	@Override
	public List<RestaurantResponseDto> getAllRestaurants() {
		List<Restaurant> restaurants = restaurantRepository.findAll();
		List<RestaurantResponseDto> restaurantResponseDtos = new ArrayList<>();
		for (Restaurant restaurnt : restaurants) {
			RestaurantResponseDto restaurantDTOFromRestaurant = RestaurantDTOBuilder
					.buildRestaurantDTOFromRestaurant(restaurnt);
			restaurantResponseDtos.add(restaurantDTOFromRestaurant);
		}
		return restaurantResponseDtos;
	}

	@Override
	public OrderResponseDto placeOrder(OrderRequestDto orderRequestDto) {

		OrderResponseDto postForObject = restTemplate.postForObject("http://localhost:8002/orders", orderRequestDto,
				OrderResponseDto.class);
		return postForObject;
	}

	// postForEntity
	@Override
	public ResponseEntity<OrderResponseDto> placeAnOrder(OrderRequestDto orderRequestDto) {

		return restTemplate.postForEntity("http://localhost:8002/orders", orderRequestDto, OrderResponseDto.class);

	}

}
