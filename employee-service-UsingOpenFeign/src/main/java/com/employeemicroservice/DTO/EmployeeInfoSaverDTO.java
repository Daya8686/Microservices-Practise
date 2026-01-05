package com.employeemicroservice.DTO;

public class EmployeeInfoSaverDTO {

private int employeeId;
	
	private String employeeName;
	
	private String bloodGroup;
	
	private String email;
	
	private AddressInfoSaver address;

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

	public AddressInfoSaver getAddress() {
		return address;
	}

	public void setAddress(AddressInfoSaver address) {
		this.address = address;
	}
	
	
}
