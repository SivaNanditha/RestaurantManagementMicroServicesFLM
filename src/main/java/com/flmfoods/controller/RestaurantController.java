package com.flmfoods.controller;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flmfoods.dto.OrderRequestDto;
import com.flmfoods.dto.OrderResponseDto;
import com.flmfoods.dto.RestaurantCreationResponse;
import com.flmfoods.dto.RestaurantRequestDto;
import com.flmfoods.dto.RestaurantResponseDto;
import com.flmfoods.service.RestaurantService;

@RestController
@RequestMapping("/restaurants")
@RefreshScope
public class RestaurantController {
	@Autowired
	private Environment environment;
	
	@Value("${discount.food}")
	private int discount;

	private final RestaurantService restaurantService;

	public RestaurantController(RestaurantService restaurantService) {
		this.restaurantService = restaurantService;
	}

	@PostMapping("/add")
	public ResponseEntity<RestaurantCreationResponse> addRestaurant(
			@RequestBody RestaurantRequestDto restaurantRequestDto) {
		RestaurantCreationResponse restaurantCreationResponse = restaurantService.addRestaurant(restaurantRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(restaurantCreationResponse);
	}

	@GetMapping("/{restaurantId}")
	public ResponseEntity<RestaurantResponseDto> getRestaurantById(@PathVariable(name = "restaurantId") long id) {

		RestaurantResponseDto restaurantById = restaurantService.getRestaurantById(id);
//		return ResponseEntity.status(HttpStatus.OK).body(restaurantById); or below anything is fine for ok
		return ResponseEntity.ok(restaurantById);
	}

	@GetMapping("/all/get-restaurants")
	public ResponseEntity<List<RestaurantResponseDto>> getAllRestaurants() {
		List<RestaurantResponseDto> allRestaurants = restaurantService.getAllRestaurants();
		return ResponseEntity.ok(allRestaurants);
	}

	@GetMapping("/name/{restaurantId}")
	public ResponseEntity<String> getRestaurantNameById(@PathVariable(name = "restaurantId") long id) {
		RestaurantResponseDto restaurantById = restaurantService.getRestaurantById(id);

		String port = environment.getProperty("local.server.port");
		return ResponseEntity.ok(restaurantById.getRestaurantName() +  " " + port);
	}

	@PostMapping("/order")
	public ResponseEntity<OrderResponseDto> placeOrder(@RequestBody OrderRequestDto orderRequestDto) {
		OrderResponseDto placeOrder = restaurantService.placeOrder(orderRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(placeOrder);
	}

	@PostMapping("/ordering")
	public ResponseEntity<OrderResponseDto> placeAnOrder(@RequestBody OrderRequestDto orderRequestDto) {
		return restaurantService.placeAnOrder(orderRequestDto);

	}
	
	@GetMapping("/discount")
	public int discount() {
		return discount;
	}
	


}
