package com.addressmicroservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.addressmicroservice.DTO.addressDTO;
import com.addressmicroservice.entity.address;
import com.addressmicroservice.service.addressService;

@RestController
public class addressController {
	
	@Autowired
	private addressService addressService;
	
	@GetMapping("address/{employeeId}")
	public addressDTO getAddressByEmp(@PathVariable ("employeeId") int employeeId) {
		return addressService.addressinfo(employeeId);
	}
	
	@PostMapping("address/saveAddressInfo")
	public ResponseEntity<String> saveAddressInfo(@RequestBody address EmpAddress){
		System.out.println(EmpAddress);
		
		return addressService.saveAddressInfo(EmpAddress);
	}
	
	@PutMapping("address/update/{employeeId}")
	public ResponseEntity<String> updateAddressInfo(@PathVariable ("employeeId") int Id,@RequestBody address updateAddress){
				return addressService.updateAddress(Id, updateAddress);
	}
}
