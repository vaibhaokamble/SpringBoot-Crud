package com.vaibhao.main.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaibhao.main.Entity.Course;

public interface CourseDao extends JpaRepository<Course, Long> {

}
