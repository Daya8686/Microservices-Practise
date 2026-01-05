package com.addressmicroservice.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.addressmicroservice.DTO.addressDTO;
import com.addressmicroservice.entity.address;
import com.addressmicroservice.repository.addressRepository;

@Service
public class addressService {
	
	@Autowired
	private addressRepository addressRepository;
	
	@Autowired
	private ModelMapper mapper;
	
	
	public addressDTO addressinfo(int employeeId) {
		Optional<address> ad=	Optional.ofNullable(addressRepository.findByEmployeeId(employeeId));
		System.out.println(ad);
		addressDTO addressDto= mapper.map(ad, addressDTO.class);
		System.out.println(addressDto);
		return addressDto;
	}


	public ResponseEntity<String> saveAddressInfo(address empAddress) {
		addressRepository.save(empAddress);
		 return ResponseEntity.status(HttpStatus.CREATED).body("Address information saved successfully.");
	}


	public ResponseEntity<String> updateAddress(int Id,address updateAddress) {
		// TODO Auto-generated method stub
		Optional<address> ad=	Optional.ofNullable(addressRepository.findByEmployeeId(Id));
		if(ad.isEmpty()) {
			System.out.println("Empty");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Address is not updated as the employee is not present with the respective EmployeeId"+Id);
			
		}
		address Updateaddress=ad.get();
		Updateaddress.setDistrict(updateAddress.getDistrict());
		Updateaddress.setLane1(updateAddress.getLane1());
		Updateaddress.setLane2(updateAddress.getLane2());
		Updateaddress.setState(updateAddress.getState());
		Updateaddress.setStreet(updateAddress.getStreet());
		Updateaddress.setZip(updateAddress.getZip());
		System.out.println(Updateaddress);
		
		addressRepository.save(Updateaddress);
		
		return ResponseEntity.status(HttpStatus.OK).body("Address is updated");
	}

}
