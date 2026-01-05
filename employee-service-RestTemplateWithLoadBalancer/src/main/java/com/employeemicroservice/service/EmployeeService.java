package com.employeemicroservice.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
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
	
//	@Autowired
//	private WebClient webClient;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private DiscoveryClient discoveryClient;
	
	@Autowired
	private LoadBalancerClient loadBalancerClient;
	
	
	
	public EmployeeDTO employeeInfo(int employeeId) {
		Optional<Employee> emp= employeeRepository.findById(employeeId);
		EmployeeDTO empDto = modelMapper.map(emp, EmployeeDTO.class);
//		------------------------------------------------------------------
//		List<ServiceInstance> instances = discoveryClient.getInstances("ADDRESS-SERVICE");
//		ServiceInstance serviceInstance = instances.get(0); 
//This will get the first instance from dicovery service registory of address and we are provide that to this rest template
//		String uriOfAddress = serviceInstance.getUri().toString();
		//by this we are providing the server directly, with this there is no loadbalancing works

//		Address address = restTemplate.getForObject(uriOfAddress+"/address/{employeId}", Address.class, employeeId);
//		empDto.setAddressResponce(address);
		//By doing this we are not dynamically balancing the load with loadbalancer which is coming 
		//with Eureka discovery client

//		-------------------------------------------------------------------
//		So we are using a different approach there here have the Spring cloud netflix eureka client in dependency 
//		it has iternally load balancer
//in POM and we are directly using this with autowired without creating the bean in main class or config class
		
		//Now by using loadbalance to distribute the request to different servers
		//this ADDRESS-SERVICE can be in caps or small letters
		String AddressUrl = loadBalancerClient.choose("ADDRESS-SERVICE").getUri().toString();
		Address AddressforObject = restTemplate.getForObject(AddressUrl+"/address/{employeId}", Address.class, employeeId);
		
		empDto.setAddressResponce(AddressforObject);
		
		return empDto;
		
	}

}
