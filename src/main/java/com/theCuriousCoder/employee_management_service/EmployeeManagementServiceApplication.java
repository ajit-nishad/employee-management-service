package com.theCuriousCoder.employee_management_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeManagementServiceApplication {

	public static void main(String[] args) {

		SpringApplication.run(EmployeeManagementServiceApplication.class, args);
		System.out.println("Hello , This application has started...");
//		System.out.println(greet());
	}
//	public static String greet(){
//		return "Hello , how are you";
//	}

}
