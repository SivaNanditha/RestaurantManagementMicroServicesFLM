package com.flmfoods.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import com.flmfoods.dto.AddressRequestDto;
import com.flmfoods.dto.ItemRequestDto;
import com.flmfoods.dto.RestaurantCreationResponse;
import com.flmfoods.dto.RestaurantRequestDto;
import com.flmfoods.dto.RestaurantResponseDto;
import com.flmfoods.model.Address;
import com.flmfoods.model.Item;
import com.flmfoods.model.Restaurant;
import com.flmfoods.repository.RestaurantRepository;


@ExtendWith(MockitoExtension.class)
public class RestaurantServiceImplTest {
	
	@Mock
	RestaurantRepository repository;
	
	@InjectMocks
	RestaurantServiceImpl restaurantServiceImpl; // restaurantServiceImpl object is created and mock objects (RestaurantRepository restaurantRepository, RestTemplate rt)are also injected
	
//	@BeforeEach
//	public void setUp() {
//		restaurantServiceImpl = new RestaurantServiceImpl(repository, null);
//	}
	
	@Test
	public void addRestaurantSuccess() {
		
		AddressRequestDto addressRequestDto = new AddressRequestDto();
		addressRequestDto.setCity("Hyderabad");
		addressRequestDto.setPincode("500084");
		
		ItemRequestDto itemRequestDto = new ItemRequestDto();
		itemRequestDto.setItemCategory("Starters");
		itemRequestDto.setItemName("Chicken Lollipop");
		
		List<ItemRequestDto> itemRequestDtosList = new ArrayList<>();
		itemRequestDtosList.add(itemRequestDto);
		
		RestaurantRequestDto resRequestDto = new RestaurantRequestDto();
		resRequestDto.setAddressRequestDto(addressRequestDto);
		resRequestDto.setItemRequestDto(itemRequestDtosList);
		resRequestDto.setRestaurantName("Thinu mawa");
		
		Restaurant restaurant = new Restaurant();
		restaurant.setRestaurantName("Thinu mawa");
		
		when(repository.save(any(Restaurant.class))).thenReturn(restaurant);
		
		RestaurantCreationResponse restaurantCreationResponse = restaurantServiceImpl.addRestaurant(resRequestDto);
		assertNotNull(restaurantCreationResponse);//checks whether restaurantCreationResponse is not null
		assertEquals("Thinu mawa", restaurantCreationResponse.getRestaurantName());
		
	}
	
	@Test
	public void testGetRestaurantByIdSuccess() {
		
		
		
		Address address = new Address();
		address.setAddressId(1L);
		address.setCity("Hyderabad");
		
		Item item  = new Item();
		item.setItemAvailable(true);
		item.setItemCategory("Starters");
		
		List<Item> items =  new ArrayList<>();
		items.add(item);
		
		Restaurant restaurant = new Restaurant();
		restaurant.setRestaurantName("Thinu mawa");
		restaurant.setRestaurantId(1L);
		restaurant.setAddress(address);
		restaurant.setItems(items);
	
		
		
		when(repository.findById(1L)).thenReturn(Optional.of(restaurant));
		RestaurantResponseDto restaurantResponseDto = restaurantServiceImpl.getRestaurantById(1);
		assertNotNull(restaurantResponseDto);
		assertEquals(1L, restaurantResponseDto.getRestaurantId());
		assertEquals("Thinu mawa", restaurantResponseDto.getRestaurantName());
	
	}

}
