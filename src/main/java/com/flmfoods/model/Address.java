package com.flmfoods.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "address")
public class Address {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long addressId;
	
	private String landmark;
	
	private String city;
	
	private String pincode;
	
	private String state;
	
	public long getAddressId() {
		return addressId;
	}
	public void setAddressId(long addressId) {
		this.addressId = addressId;
	}
	public String getLandmark() {
		return landmark;
	}
	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public Address(long addressId, String landmark, String city, String pincode, String state) {
		super();
		this.addressId = addressId;
		this.landmark = landmark;
		this.city = city;
		this.pincode = pincode;
		this.state = state;
	}
	public Address(String landmark, String city, String pincode, String state) {
		super();
		this.landmark = landmark;
		this.city = city;
		this.pincode = pincode;
		this.state = state;
	}
	public Address() {
		
	}


}
