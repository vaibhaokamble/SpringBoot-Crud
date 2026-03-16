package org.vaibhao.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.vaibhao.main.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    //All CRUD Database Method


}