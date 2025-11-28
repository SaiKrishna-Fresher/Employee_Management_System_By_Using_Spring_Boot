package com.employee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="employee_details")
public class EmployeeDetails 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
   private int empId;
	@Column(nullable = false , name = "emp_name")
   private String empName;
	@Column(nullable = false ,unique = true , name="emp_emailid" )
   private String emailId;
	@Column(nullable = false , name="emp_salary")
   private double salary;
	@Column(nullable = false, unique = true , name="emp_mobilenumber")
   private long mobileNumber;
	@Column(nullable = false, name="dept_no")
   private int deptNo;
	@Column(nullable = false, name="emp_address")
   private String address;
	@Column(nullable = false, name="emp_gender")
   private String gender;
   
}
