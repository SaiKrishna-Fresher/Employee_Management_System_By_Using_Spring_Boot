package com.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*@SpringBootApplication is the combination of @SpringBootConfiguration,
 * @EnableAutoConfiguration , @ComponentScan
 * It is used to run the spring boot project
 * It is used to enable the Auto Configuration
 * It is used to enable Spring boot Configuration
 * It is used to show the path of component classes */

@SpringBootApplication
public class EmployeeManagementSystemByUsingSpringBootApplication {

	public static void main(String[] args) 
	{
		SpringApplication.run(EmployeeManagementSystemByUsingSpringBootApplication.class, args);
	}

}
