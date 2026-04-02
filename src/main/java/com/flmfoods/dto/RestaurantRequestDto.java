package com.flmfoods.dto;

import java.util.List;

public class RestaurantRequestDto {
	 private String restaurantName;
	 private String phoneNum;
	 private AddressRequestDto addressRequestDto;
	 private List<ItemRequestDto> itemRequestDto;
	 
	 public RestaurantRequestDto(String restaurantName, String phoneNum, AddressRequestDto addressRequestDto,
			List<ItemRequestDto> itemRequestDto) {
		super();
		this.restaurantName = restaurantName;
		this.phoneNum = phoneNum;
		this.addressRequestDto = addressRequestDto;
		this.itemRequestDto = itemRequestDto;
	 }
	 public RestaurantRequestDto() {
		super();
		// TODO Auto-generated constructor stub
	 }
	 public String getRestaurantName() {
		 return restaurantName;
	 }
	 public void setRestaurantName(String restaurantName) {
		 this.restaurantName = restaurantName;
	 }
	 public String getPhoneNum() {
		 return phoneNum;
	 }
	 public void setPhoneNum(String phoneNum) {
		 this.phoneNum = phoneNum;
	 }
	 public AddressRequestDto getAddressRequestDto() {
		 return addressRequestDto;
	 }
	 public void setAddressRequestDto(AddressRequestDto addressRequestDto) {
		 this.addressRequestDto = addressRequestDto;
	 }
	 public List<ItemRequestDto> getItemRequestDto() {
		 return itemRequestDto;
	 }
	 public void setItemRequestDto(List<ItemRequestDto> itemRequestDto) {
		 this.itemRequestDto = itemRequestDto;
	 }

}
