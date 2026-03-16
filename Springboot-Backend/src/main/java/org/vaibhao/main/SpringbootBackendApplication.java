package org.vaibhao.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.vaibhao.main.Entity.Employee;
import org.vaibhao.main.repository.EmployeeRepository;

@SpringBootApplication
public class SpringbootBackendApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootBackendApplication.class, args);
	}

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public void run(String... args) throws Exception {

		Employee employee = new Employee();
		employee.setFirstname("vaibhao");
		employee.setLastname("kamble");
		employeeRepository.save(employee);

		Employee employee1 = new Employee();
		employee1.setFirstname("shruti");
		employee1.setLastname("kamble");
		employeeRepository.save(employee1);

		Employee employee2 = new Employee();
		employee2.setFirstname("pranali");
		employee2.setLastname("Lambu");
		employeeRepository.save(employee2);

	}
}