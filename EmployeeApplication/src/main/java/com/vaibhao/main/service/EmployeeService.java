package com.vaibhao.main.service;

import java.util.List;

import com.vaibhao.main.entity.Employee;

public interface EmployeeService {

	Employee saveEmployee(Employee emp);

	List<Employee> getEmployees();

	Employee getEmployeeById(int id);

	Employee updateEmployee(int id, Employee emp);

	void deleteEmployee(int id);
}
