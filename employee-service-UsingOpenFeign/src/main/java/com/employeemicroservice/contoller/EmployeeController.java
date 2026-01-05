package com.employeemicroservice.contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.employeemicroservice.DTO.EmployeeDTO;
import com.employeemicroservice.DTO.EmployeeInfoSaverDTO;
import com.employeemicroservice.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping("employee/{employeeId}")
	public EmployeeDTO getEmployee(@PathVariable ("employeeId") int employeeId) {
		
		return employeeService.employeeInfo(employeeId);
		
	}
	
	@PostMapping("employee/saveInfo")
	public ResponseEntity<?> saveEmployeeInfo(@RequestBody EmployeeInfoSaverDTO emp ){
		
	return	employeeService.saveEmpInfo(emp);
	}
	
	@PutMapping("employee/update/{employeeId}")
	public ResponseEntity<?> updateEmployeeInfo(@PathVariable("employeeId") int Id, @RequestBody EmployeeInfoSaverDTO employeeAndAddress){
	return 	employeeService.updateEmpInfo(Id, employeeAndAddress);
	}

}
