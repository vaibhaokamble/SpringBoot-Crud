package com.vaibhao.main.services;
//

//import java.util.ArrayList;
//import java.util.List;
//import java.util.stream.Collector;
//import java.util.stream.Collectors;
//
//import com.vaibhao.main.SpringRestApplication;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.vaibhao.main.Entity.Course;
//import com.vaibhao.main.dao.CourseDao;
//
//@Service
//public class CourseServiceImpl implements CourseService {
//
//	@Autowired
//	private CourseDao courseDao;
//
//	private final SpringRestApplication springRestApplication;
//
//	List<Course> list;
//
//	public CourseServiceImpl(SpringRestApplication springRestApplication) {
//		list = new ArrayList<>();
//		list.add(new Course(123, "java", "java detaials"));
//		list.add(new Course(143, "spring", "spring details"));
//		list.add(new Course(159, "springboot", "springboot details"));
//		this.springRestApplication = springRestApplication;
//	}
//
//	@Override
//	public List<Course> getCourses() {
//
//		return list;
//	}
//
//	@Override
//	public Course getCourse(long courseId) {
//
//		Course c = null;
//
//		for (Course course : list) {
//			if (course.getId() == courseId) {
//				c = course;
//				break;
//			}
//		}
//		return c;
//	}
//
//	@Override
//	public Course addCourse(Course course) {
//
////		list.add(course);
//		return course;
//
//	}
//
//	@Override
//	public Course updateCourse(Course course) {
//		list.forEach(e -> {
//			if (e.getId() == course.getId()) {
//				e.setTitle(course.getTitle());
//				e.setDescription(course.getDescription());
//			}
//		});
//		return course;
//	}
//
//	@Override
//	public Course deleteCourse(Long parseLong) {
//
//		Course removedCourse = null;
//
//		for (Course course : list) {
//			if (course.getId() == parseLong) {
//				removedCourse = course;
//			}
//		}
//
//		list = this.list.stream().filter(e -> e.getId() != parseLong).collect(Collectors.toList());
//
//		return removedCourse;
//	}
//
//	@Override
//	public List<Course> getCourses() {
//		return null;
//	}
//
//	@Override
//	public Course getCourse(long courseId) {
//		return (Course) courseDao.findAll();
//	}
//}

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vaibhao.main.Entity.Course;
import com.vaibhao.main.dao.CourseDao;

// _____________DAO METHOD_________________

@Service
public class CourseServiceImpl implements CourseService {
	@Autowired
	private CourseDao courseDao;

	@Override
	public List<Course> getCourses() {

		return courseDao.findAll();
	}

	// All Courses

	@Override
	public Course getCourse(long courseId) {

		return courseDao.getOne(courseId);
	}

	// Add Courses
	@Override
	public Course addCourse(Course course) {
		courseDao.save(course);
		return course;
	}

	// Update Courses
	@Override
	public Course updateCourse(Course course) {
		courseDao.save(course);
		return course;
	}

	// Delete Courses
	@Override
	public Course deleteCourse(Long parsLong) {
		Course entity = courseDao.getOne(parsLong);
		courseDao.delete(entity);
		return entity;
	}
}
