package com.vaibhao.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vaibhao.main.entity.Employee;
import com.vaibhao.main.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository repository;

	@Override
	public Employee saveEmployee(Employee emp) {
		return repository.save(emp);
	}

	@Override
	public List<Employee> getEmployees() {
		System.out.println("inside getall");
		return repository.findAll();
	}

	@Override
	public Employee getEmployeeById(int id) {
		return repository.findById(id).orElse(null);
	}

	@Override
	public Employee updateEmployee(int id, Employee emp) {

		Employee existing = repository.findById(id).orElse(null);

		if (existing != null) {
			existing.setName(emp.getName());
			existing.setEmail(emp.getEmail());
			existing.setDepartment(emp.getDepartment());
			existing.setSalary(emp.getSalary());

			return repository.save(existing);
		}

		return null;
	}

	@Override
	public void deleteEmployee(int id) {
		repository.deleteById(id);
	}
}