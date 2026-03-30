package com.codegnan.app.springjavawebapp05.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.app.springjavawebapp05.dao.EmployeeDao;
import com.codegnan.app.springjavawebapp05.entity.Employee;

@Service
public class EmployeeService {
	private EmployeeDao employeeDao;
	
	@Autowired
	private EmployeeService(EmployeeDao employeeDao) {
		this.employeeDao = employeeDao;
	}
	
	public boolean signUpEmployee(Employee employee) {
		return employeeDao.insertEmployee(employee);
	}
	
	public boolean signInEmployee(Employee employee) {
		return employeeDao.searchEmployeeByEmailAndPassword(employee);
	}
}