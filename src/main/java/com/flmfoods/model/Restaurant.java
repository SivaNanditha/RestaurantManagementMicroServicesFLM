package com.flmfoods.model;



import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "restaurants")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Restaurant {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long restaurantId;
	
	private String restaurantName;
	
	private String phoneNum;
	
	private  double rating;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "address_Id")
	private  Address address;
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "restaurant_id")
	private List<Item> items; //normally in bidirectional we will write join column  in items class but we are following uni directional so in the restaurant class onlu we need to use restaurant id on items to add restaurant id column in items table

	public Restaurant(String restaurantName, String phoneNum, double rating, Address address, List<Item> items) {
		super();
		this.restaurantName = restaurantName;
		this.phoneNum = phoneNum;
		this.rating = rating;
		this.address = address;
		this.items = items;
	}

	

	
	
	

}
