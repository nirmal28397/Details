package com.EmployeeDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.EmployeeEntity.EmployeeDTO;
import com.EmployeeRepository.EmployeeRepsoitory;

@Repository
public class EmployeeDao {
	@Autowired
	EmployeeRepsoitory employeeRepository;
	public String post(List<EmployeeDTO>emp) {
		employeeRepository.saveAll(emp);
		return "Saved Successfully";
		
	}
	public List<EmployeeDTO>get() {
		 return employeeRepository.findAll();  
	}
	public String update(int a,EmployeeDTO emp) {
		 EmployeeDTO ee=employeeRepository.findById(a).get();
		 ee.setName(emp.getName());
		 ee.setAge(emp.getAge());
		 ee.setDepartment(emp.getDepartment());
		 ee.setSalary(emp.getSalary());
		 employeeRepository.save(ee);
		    return("updated Successfully");
	}
	public EmployeeDTO view(int a) {
		return employeeRepository.findById(a).orElse(null); 
	}
	public String delete(int a) {
		employeeRepository.deleteById(a);
		 return "Deleted Successfully";
		
	}
	
}
