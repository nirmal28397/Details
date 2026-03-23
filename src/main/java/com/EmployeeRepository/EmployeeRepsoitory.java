package com.EmployeeRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.EmployeeEntity.EmployeeEntity;

public interface EmployeeRepsoitory extends JpaRepository<EmployeeEntity, Integer>{

}
