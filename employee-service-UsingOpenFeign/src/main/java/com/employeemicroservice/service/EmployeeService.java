package com.employeemicroservice.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.employeemicroservice.DTO.Address;
import com.employeemicroservice.DTO.AddressInfoSaver;
import com.employeemicroservice.DTO.EmployeeDTO;
import com.employeemicroservice.DTO.EmployeeInfoSaverDTO;
import com.employeemicroservice.Entity.Employee;
import com.employeemicroservice.FeignClient.AddressFeignClient;
import com.employeemicroservice.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private AddressFeignClient addressFeignClient;
	
	public EmployeeDTO employeeInfo(int employeeId) {
		Optional<Employee> emp= employeeRepository.findById(employeeId);
		EmployeeDTO empDto = modelMapper.map(emp, EmployeeDTO.class);
		Address address= addressFeignClient.getAddressByEmp(employeeId);
		empDto.setAddressResponce(address);
		
		return empDto;
		
	}

	public ResponseEntity<String> saveEmpInfo(EmployeeInfoSaverDTO emp) {
//		try {
		Employee empData= modelMapper.map(emp, Employee.class);
		System.out.println(empData);
		
		Employee employeeSave = employeeRepository.save(empData);
		  System.out.println("-------------------------");
		  
		  AddressInfoSaver addressSaver= emp.getAddress();
			
		  addressSaver.setEmployeeId(employeeSave.getEmployeeId());
		  System.out.println(addressSaver);
		ResponseEntity<String> saveAddressInfo = addressFeignClient.saveAddressInfo(addressSaver);
		
		
		  System.out.println(saveAddressInfo);
		  String messageFromAddress=  saveAddressInfo.getBody();
		  System.out.println(messageFromAddress);
		 
		return ResponseEntity.status(HttpStatus.CREATED).body("Employee information saved successfully." +messageFromAddress);
//		
	}
//	  AddressInfoSaver addressSaver= emp.getAddress();
//		
//	  addressSaver.setEmployeeId(employeeSave.getEmployeeId());
//	  System.out.println(addressSaver);
//	  ResponseEntity<?> saveAddressInfo = addressFeignClient.saveAddressInfo(addressSaver);
//      if (saveAddressInfo != null && saveAddressInfo.getStatusCode().is2xxSuccessful()) {
//          System.out.println("Address saved successfully");
//          String messageFromAddress = (String) saveAddressInfo.getBody();
//          System.out.println(messageFromAddress);
//          return new ResponseEntity<>("Employee Info and " + messageFromAddress, HttpStatus.CREATED);
//      } else {
//          System.out.println("Failed to save address");
//          // Handle failure scenario
//          return new ResponseEntity<>("Failed to save address", HttpStatus.INTERNAL_SERVER_ERROR);
//      }
//  } catch (Exception e) {
//      System.out.println("Error occurred while saving employee info: " + e.getMessage());
//      // Handle exception
//      return new ResponseEntity<>("Error occurred while saving employee info", HttpStatus.INTERNAL_SERVER_ERROR);
//  }
//}
//
//}

	public ResponseEntity<String> updateEmpInfo(int id, EmployeeInfoSaverDTO employeeAndAddress) {
		// TODO Auto-generated method stub
		Employee emp = modelMapper.map(employeeAndAddress, Employee.class);
		Optional<Employee> empById = employeeRepository.findById(id);
		if(empById.isEmpty()) {
			System.out.println("Empty");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee with provided ID doesn't exits"+ id);
		}
		Employee employeeUpdate=empById.get();
		employeeUpdate.setBloodGroup(emp.getBloodGroup());
		employeeUpdate.setEmail(emp.getEmail());
		employeeUpdate.setEmployeeName(emp.getEmployeeName());
		employeeRepository.save(employeeUpdate);
		
		AddressInfoSaver address=employeeAndAddress.getAddress();
		ResponseEntity<String> updateAddressInfo = addressFeignClient.updateAddressInfo(id, address);
		String addressMessage=null;
		if(updateAddressInfo!=null && updateAddressInfo.getStatusCode().is2xxSuccessful()) {
		addressMessage=updateAddressInfo.getBody();
		}
		return ResponseEntity.status(HttpStatus.OK).body("Employee is updated and " + addressMessage);
		
	}
}
		  
