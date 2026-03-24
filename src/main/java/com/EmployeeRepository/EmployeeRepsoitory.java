package com.EmployeeRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.EmployeeEntity.EmployeeDTO;

public interface EmployeeRepsoitory extends JpaRepository<EmployeeDTO, Integer>{

}
