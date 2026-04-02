package com.flmfoods.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RestaurantResponseDto {

	private long restaurantId;

	private String restaurantName;

	private String phoneNum;

	private double rating;
	
	private AddressResponseDto addressResponseDto;
	
	private List<ItemResponseDto> itemResponseDto;

}
