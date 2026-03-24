package com.EmployeeService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EmployeeDao.EmployeeDao;
import com.EmployeeEntity.EmployeeDTO;

@Service

public class EmployeeService {
@Autowired
EmployeeDao employeeDao;
public String post(List<EmployeeDTO>emp) { 
	return employeeDao.post(emp);
}
public List <EmployeeDTO>get() {
	return employeeDao.get();
}
public String update(int a,EmployeeDTO emp) {
	return employeeDao.update(a,emp);
}
public EmployeeDTO view(int a) {
	return employeeDao.view(a);
}
public String delete(int a) {
	return employeeDao.delete(a);
}
}
