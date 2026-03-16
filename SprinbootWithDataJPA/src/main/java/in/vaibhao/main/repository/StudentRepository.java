package in.vaibhao.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.vaibhao.main.entities.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
	
}
