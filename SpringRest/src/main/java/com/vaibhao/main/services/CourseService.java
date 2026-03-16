package com.vaibhao.main.services;

import java.util.List;

import com.vaibhao.main.Entity.Course;

public interface CourseService {
	public List<Course> getCourses();

	public Course getCourse(long courseId);

	public Course addCourse(Course course);

	public Course updateCourse(Course course);

	public Course deleteCourse(Long parsLong);
}
