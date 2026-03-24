package com.EmployeeController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EmployeeEntity.EmployeeDTO;
import com.EmployeeService.EmployeeService;

@RestController
@RequestMapping(value="/api")

public class EmployeeController {
	@Autowired
	EmployeeService employeeService;
	
	@PostMapping(value="/postDetails")
	
	public String addUser(@RequestBody List<EmployeeDTO>emp) {
		System.out.println(emp);
		return employeeService.post(emp); 
	}
	@GetMapping(value="/getAllDetails")
	public List<EmployeeDTO>getAllUser() { 
		return employeeService.get();
		
	}
	@PutMapping(value="/updatedetails/{a}")
	public String updateUser(@PathVariable int a, @RequestBody EmployeeDTO emp) { 
		return employeeService.update(a,emp);
	}
	@GetMapping(value="/viewDetails") 
	public EmployeeDTO viewUser(@RequestParam int a) {
		return employeeService.view(a); 
	}
	@DeleteMapping(value="/deleteDetails/{a}") 
	public String deleteUser(@PathVariable int a) {
		return employeeService.delete(a); 
	}
	
	

}
