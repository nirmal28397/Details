package com.EmployeeService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EmployeeDao.EmployeeDao;
import com.EmployeeEntity.EmployeeEntity;

@Service

public class EmployeeService {
@Autowired
EmployeeDao ed;
public String post(List<EmployeeEntity>emp) {
	return ed.post(emp);
}
public List <EmployeeEntity>get() {
	return ed.get();
}
public String update(int a,EmployeeEntity emp) {
	return ed.update(a,emp);
}
public EmployeeEntity view(int a) {
	return ed.view(a);
}
public String delete(int a) {
	return ed.delete(a);
}
}
