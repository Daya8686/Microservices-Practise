package com.employeemicroservice.DTO;

import org.springframework.stereotype.Component;

@Component
public class Address {
	
	private String addressId;
	
	private String lane1;
	
	private String lane2;
	
	private String state;
	
	private int zip;

	
	public String getAddressId() {
		return addressId;
	}

	public void setAddressId(String addressId) {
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

	

	@Override
	public String toString() {
		return "Address [addressId=" + addressId + ", lane1=" + lane1 + ", lane2=" + lane2 + ", state=" + state
				+ ", zip=" + zip + "]";
	}

	public Address() {
		super();
	}
	
	

}
