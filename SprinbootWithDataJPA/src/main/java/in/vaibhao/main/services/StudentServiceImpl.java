package in.vaibhao.main.services;

import java.lang.annotation.Retention;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.vaibhao.main.entities.Student;
import in.vaibhao.main.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public boolean addStudentDetails(Student std) {
		boolean status = false;
		try {

			studentRepository.save(std);
			status = true;
		} catch (Exception e) {
			e.printStackTrace();
			status = false;
		}
		return true;
	}

	@Override
	public List<Student> getAllStdDetails() {

		return studentRepository.findAll();
	}

	@Override
	public Student getStdDatails(long id) {
		Optional<Student> optional = studentRepository.findById(id);

		if (optional.isPresent()) {
			return optional.get();
		}
		return null;

	}

	@Override
	public boolean updateStdDetails(long id, float mark) {
		Student std = getStdDatails(id);
		if (std != null) {
			std.setMark(mark);
			studentRepository.save(std);
			return true;

		}
		return false;

	}

	@Override
	public boolean deleteStdDetails(long id) {
		boolean status = false;

		try {
			studentRepository.deleteById(id);
			status = true;
		} catch (Exception e) {
			e.printStackTrace();
			status = false;
		}
		return status;
	}

}
