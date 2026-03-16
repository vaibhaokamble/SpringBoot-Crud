package in.vaibhao.main.services;

import java.util.List;

import in.vaibhao.main.entities.Student;

public interface StudentService {
	public boolean addStudentDetails(Student std);

	public List<Student> getAllStdDetails();

	public Student getStdDatails(long id);

	public boolean updateStdDetails(long id, float mark);

	public boolean deleteStdDetails(long id);
}
