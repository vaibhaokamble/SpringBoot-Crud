package com.vaibhao.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaibhao.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
