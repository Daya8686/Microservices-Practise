package com.addressmicroservice.DTO;

import org.springframework.stereotype.Component;

@Component
public class addressDTO {
	
	private int addressId;
	
	private String lane1;
	
	private String lane2;
	
	private String state;
	
	private int zip;
	
	private String street;
	
	private String district;

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	
	public String getLane1() {
		return lane1;
	}

	public void setLane1(String lane1) {
		this.lane1 = lane1;
	}

	public String getLane2() {
		return lane2;
	}

	public void setLane2(String lane2) {
		this.lane2 = lane2;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public int getZip() {
		return zip;
	}

	public void setZip(int zip) {
		this.zip = zip;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	

	@Override
	public String toString() {
		return "addressDTO [addressId=" + addressId + ", lane1=" + lane1 + ", lane2=" + lane2 + ", state=" + state
				+ ", zip=" + zip + ", street=" + street + ", district=" + district + "]";
	}

	public addressDTO() {
		super();
	}
	
	

}
