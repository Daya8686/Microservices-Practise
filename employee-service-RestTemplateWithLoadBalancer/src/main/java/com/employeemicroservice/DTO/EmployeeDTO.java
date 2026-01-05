package com.employeemicroservice.DTO;

import org.springframework.stereotype.Component;

@Component
public class EmployeeDTO {
	
	private int employeeId;
	
	private String employeeName;
	
	private String bloodGroup;
	
	private String email;
	
	private Address addressResponce;

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Address getAddressResponce() {
		return addressResponce;
	}

	public void setAddressResponce(Address addressResponce) {
		this.addressResponce = addressResponce;
	}

	@Override
	public String toString() {
		return "EmployeeDTO [employeeId=" + employeeId + ", employeeName=" + employeeName + ", bloodGroup=" + bloodGroup
				+ ", email=" + email + ", addressResponce=" + addressResponce + "]";
	}

	public EmployeeDTO() {
		super();
	}
	
	
}
