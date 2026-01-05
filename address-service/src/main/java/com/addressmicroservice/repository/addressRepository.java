package com.addressmicroservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.addressmicroservice.entity.address;

@Repository
public interface addressRepository extends JpaRepository<address, Integer> {
	
	address findByEmployeeId(int employeeId);

}
