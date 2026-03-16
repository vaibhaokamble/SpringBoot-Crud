package com.example.vaibhao.repository;

import java.util.function.ToDoubleBiFunction;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.vaibhao.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
