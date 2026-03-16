package com.vaibhao.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaibhao.main.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
