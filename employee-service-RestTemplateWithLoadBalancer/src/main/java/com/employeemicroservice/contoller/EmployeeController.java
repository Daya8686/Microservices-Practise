package com.employeemicroservice.contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.employeemicroservice.DTO.EmployeeDTO;
import com.employeemicroservice.service.EmployeeService;

@RestController

public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	
	@GetMapping("employee/{employeeId}")
	public EmployeeDTO getEmployee(@PathVariable ("employeeId") int employeeId) {
		
		return employeeService.employeeInfo(employeeId);
		
	}

}
