package com.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class EmployeeDetailsDTO 
{
	@NotNull(message = "Employee name should not be null")
	@NotBlank(message = "Emplyee name should not contain spaces at starting")
	@Pattern(regexp = "^[A-Za-z]+$",message = "Name should not conatins digits")
   private String empName;
	@Email(message = "Invalid emailId")
   private String emailId;
	@NotNull(message = "Employee salary should not be null")
	@PositiveOrZero(message = "Salary should be Zero or More than Zero")
   private double salary;
	@NotNull(message = "Employee mobile number should not be null")
	@Max(value = 9999999999l,message = "Invalid mobile number")
	@Min(value = 6000000000l,message = "Mobile number should start with 6 or 7 or 8 or 9")
   private long mobileNumber;
	@PositiveOrZero(message = "DeptNo should be Zero or More than Zero")
   private int deptNo;
	@NotNull(message = "Employee address should not be null")
   private String address;
	@NotNull(message = "Employee gender should not be null")
   private String gender;
   
}
