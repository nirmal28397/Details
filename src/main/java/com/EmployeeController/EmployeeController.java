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

import com.EmployeeEntity.EmployeeEntity;
import com.EmployeeService.EmployeeService;

@RestController
@RequestMapping(value="/api")

public class EmployeeController {
	@Autowired
	EmployeeService es;
	
	@PostMapping(value="/post")
	
	public String post(@RequestBody List<EmployeeEntity>emp) {
		System.out.println(emp);
		return es.post(emp);
	}
	@GetMapping(value="/getDetails")
	public List<EmployeeEntity>get() {
		return es.get();
		
	}
	@PutMapping(value="/updatedetails/{a}")
	public String update(@PathVariable int a, @RequestBody EmployeeEntity emp) {
		return es.update(a,emp);
	}
	@GetMapping(value="/viewDetails") 
	public EmployeeEntity view(@RequestParam int a) {
		return es.view(a);
	}
	@DeleteMapping(value="/deleteDetails/{a}") 
	public String delete(@PathVariable int a) {
		return es.delete(a);
	}
	
	

}
