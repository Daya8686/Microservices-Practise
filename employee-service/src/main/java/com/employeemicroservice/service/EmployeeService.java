package com.employeemicroservice.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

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
	
	private RestTemplate restTemplate;
	
	public EmployeeService(RestTemplateBuilder restTemplateBuilder, @Value("${app.base.url}") String url ) {
		this.restTemplate=restTemplateBuilder.rootUri(url).build();
	}
	
	public EmployeeDTO employeeInfo(int employeeId) {
		Optional<Employee> emp= employeeRepository.findById(employeeId);
		EmployeeDTO empDto = modelMapper.map(emp, EmployeeDTO.class);
		Address address= restTemplate.getForObject("/address/{employeeId}", Address.class, employeeId);
		empDto.setAddressResponce(address);
		return empDto;
		
	}

}
