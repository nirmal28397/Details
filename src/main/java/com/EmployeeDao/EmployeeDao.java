package com.EmployeeDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.EmployeeEntity.EmployeeEntity;
import com.EmployeeRepository.EmployeeRepsoitory;

@Repository
public class EmployeeDao {
	@Autowired
	EmployeeRepsoitory er;
	public String post(List<EmployeeEntity>emp) {
		er.saveAll(emp);
		return "Saved Successfully";
		
	}
	public List<EmployeeEntity>get() {
		 return er.findAll();
	}
	public String update(int a,EmployeeEntity emp) {
		 EmployeeEntity ee=er.findById(a).get();
		 ee.setName(emp.getName());
		 ee.setAge(emp.getAge());
		 ee.setDepartment(emp.getDepartment());
		 ee.setSalary(emp.getSalary());
		    er.save(ee);
		    return("updated Successfully");
	}
	public EmployeeEntity view(int a) {
		return er.findById(a).orElse(null); 
	}
	public String delete(int a) {
		 er.deleteById(a);
		 return "Deleted Successfully";
		
	}
	
}
