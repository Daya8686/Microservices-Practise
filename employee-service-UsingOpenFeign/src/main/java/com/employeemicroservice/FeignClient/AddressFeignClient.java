package com.employeemicroservice.FeignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.employeemicroservice.DTO.Address;
import com.employeemicroservice.DTO.AddressInfoSaver;

@FeignClient(name="address-service")
public interface AddressFeignClient {
	
	@GetMapping("address/{employeeId}")
	public Address getAddressByEmp(@PathVariable ("employeeId") int employeeId);

	
	@PostMapping("address/saveAddressInfo" )
	public ResponseEntity<String> saveAddressInfo(@RequestBody AddressInfoSaver address);
	
	
	@PutMapping("address/update/{employeeId}")
	public ResponseEntity<String> updateAddressInfo(@PathVariable ("employeeId") int Id,@RequestBody AddressInfoSaver updateAddress);
}
