package com.employeemicroservice.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.employeemicroservice.DTO.Address;
import com.employeemicroservice.DTO.EmployeeDTO;
import com.employeemicroservice.Entity.Employee;
import com.employeemicroservice.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private WebClient webClient;
	
	public EmployeeDTO employeeInfo(int employeeId) {
		Optional<Employee> emp= employeeRepository.findById(employeeId);
		EmployeeDTO empDto = modelMapper.map(emp, EmployeeDTO.class);
		Address address= webClient.get().uri("address/{EMPID}",employeeId).retrieve().bodyToMono(Address.class).block();
		empDto.setAddressResponce(address);
		return empDto;
		
	}

}
