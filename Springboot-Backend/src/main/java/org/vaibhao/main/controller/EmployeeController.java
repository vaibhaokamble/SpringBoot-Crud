package org.vaibhao.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.vaibhao.main.Entity.Employee;
import org.vaibhao.main.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping
    public List<Employee> getAllEmployee(){
        return  employeeRepository.findAll();
    }

    //build create employee rest api

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){
        return employeeRepository.save(employee);
    }

    //build get employee by id REST API

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Employee>> getEmployeeById(long id){


    Optional<Employee> employee = employeeRepository.findById(id);
     return    ResponseEntity.ok(employee);

    }
}
