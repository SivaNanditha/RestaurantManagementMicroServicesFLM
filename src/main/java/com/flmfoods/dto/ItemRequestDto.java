package com.flmfoods.dto;

public class ItemRequestDto {
	
	private String itemName;
	
	private double itemPrice;
	
	private String itemType;
	
	private String itemCategory;

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public double getItemPrice() {
		return itemPrice;
	}

	public void setItemPrice(double itemPrice) {
		this.itemPrice = itemPrice;
	}

	public String getItemType() {
		return itemType;
	}

	public void setItemType(String itemType) {
		this.itemType = itemType;
	}

	public String getItemCategory() {
		return itemCategory;
	}

	public void setItemCategory(String itemCategory) {
		this.itemCategory = itemCategory;
	}

	public ItemRequestDto(String itemName, double itemPrice, String itemType, String itemCategory) {
		super();
		this.itemName = itemName;
		this.itemPrice = itemPrice;
		this.itemType = itemType;
		this.itemCategory = itemCategory;
	}

	public ItemRequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
