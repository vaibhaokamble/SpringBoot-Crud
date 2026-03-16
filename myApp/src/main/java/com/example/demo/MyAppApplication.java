package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyAppApplication.class, args);

		Dev obj = new Dev();
		Laptop obj1 = new Laptop();
		obj.build();

		obj1.compile();
	}

}
