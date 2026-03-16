package in.vaibhao.main;

import java.io.ObjectInputFilter.Status;
import java.util.Iterator;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.vaibhao.main.entities.Student;
import in.vaibhao.main.services.StudentService;
import in.vaibhao.main.services.StudentServiceImpl;

@SpringBootApplication
public class SprinbootWithDataJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SprinbootWithDataJpaApplication.class, args);
		StudentService stdService = context.getBean(StudentServiceImpl.class);

		// ............Insert OPeration................

		Student std = new Student();
		std.setMark(24);
		std.setName("Runjhun");
		std.setRoll_no(46);
		boolean status = stdService.addStudentDetails(std);
		if (status) {
			System.out.println("Student Inserted Successfully");
		} else {
			System.out.println("Student not inserted ");
		}

		// .............Select Operation..................

		
//		  List<Student> stdList = stdService.getAllStdDetails();
//		  
//		  for (Student std : stdList) { System.out.println("id: " + std.getId());
//		  System.out.println("Marks: " + std.getMark()); System.out.println("Name: " +
//		  std.getName()); System.out.println("Roll_Number:  " + std.getRoll_no());
//		  
//		  System.out.println("____________________________________"); }
//		 

		// ............Select Operation One by One.......................

//		 Student std = stdService.getStdDatails(1L); System.out.println("id: " +
//		  std.getId()); System.out.println("Marks: " + std.getMark());
//		  System.out.println("Name: " + std.getName());
//		  System.out.println("Roll_Number:  " + std.getRoll_no());
//		  
		 

		// ......................Update Operation.................

		
//		  boolean status = stdService.updateStdDetails(1L, 96.7f); if (status) {
//		  System.out.println("Student Update Successfully"); } else {
//		  System.out.println("Student Not Update"); }
//		 

		// ...........Delete Operation..............

		
//		  boolean status = stdService.deleteStdDetails(4L); if (status) {
//		  System.out.println("Student Delete Successfully"); } else {
//		  System.out.println("Student Not Deleted"); }
//		  
//		
	}

}
