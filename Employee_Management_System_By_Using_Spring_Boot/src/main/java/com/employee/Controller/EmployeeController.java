package com.employee.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.employee.EmployeeManagementSystemByUsingSpringBootApplication;
import com.employee.dto.EmployeeDetailsDTO;
import com.employee.entity.EmployeeDetails;
import com.employee.exception.EmplyeeExceptionHandler;
import com.employee.repository.EmployeeRepository;
import com.employee.service.EmployeeService;

import jakarta.validation.Valid;

@Controller
public class EmployeeController 
{

    private final EmployeeRepository employeeRepository;

    private final EmplyeeExceptionHandler emplyeeExceptionHandler;
	@Autowired
	private EmployeeService employeeService;
	
	private final EmployeeManagementSystemByUsingSpringBootApplication employeeManagementSystemByUsingSpringBootApplication;
	 public EmployeeController(EmployeeManagementSystemByUsingSpringBootApplication employeeManagementSystemByUsingSpringBootApplication, EmplyeeExceptionHandler emplyeeExceptionHandler, EmployeeRepository employeeRepository) 
	 {
		this.employeeManagementSystemByUsingSpringBootApplication = employeeManagementSystemByUsingSpringBootApplication;
		this.emplyeeExceptionHandler = emplyeeExceptionHandler;
		this.employeeRepository = employeeRepository;
	}
	 
	@RequestMapping("/registrationPage")
    public String employeeRegistrationPage(Model model)
    {
    	model.addAttribute("EmployeeDetails", new EmployeeDetailsDTO());
    	return "EmployeeRegistration";
    }
	
	
	@RequestMapping("/registration")
	public String employeeRegistration( @Valid EmployeeDetailsDTO employeeDetailsDTO)
	{
		//System.out.println(employeeDetailsDTO);
		employeeService.employeeRegistration(employeeDetailsDTO);
		 List<EmployeeDetails> allEmployeeDetails=employeeService.getAllEmployeeDetails();
		
		return "redirect:/getAllEmployeeDetails";
	}
	
	@RequestMapping("/getAllEmployeeDetails")
	public String getAllEmployeeDetails(Model model)
	{
		List<EmployeeDetails> allDetaiEmployeeDetails=employeeService.getAllEmployeeDetails();
		//System.out.println(allDetaiEmployeeDetails);
		model.addAttribute("listOfEmployeeDetails", allDetaiEmployeeDetails);
		return "DisplayAllEmployeeDetails";
	}
	
	@RequestMapping("/deletebyid")
	public String deleteById(int empId)
	{
		System.out.println(empId);
		employeeService.deleteEmployeeDetailsByUsingId(empId);
		return "redirect:/getAllEmployeeDetails";
	}
	
	@RequestMapping("/getbyid")
	public String getEmployeeId(int empId ,Model model)
	{
		System.out.println(empId);
		EmployeeDetails employeeDetails=employeeService.selectEmployeeDetailsByUsingId(empId);
		System.out.println(employeeDetails);
		model.addAttribute("employeedetails", employeeDetails);
		return "UpdateEmployeeDetails";
	}
	
	@RequestMapping("/updateemployeedeatils")
	public void updateEmployeeDetails(EmployeeDetails employeeDetails)
	{
		System.out.println(employeeDetails);
		employeeService.updateEmployeeNameOrAddressOrSalaryOrEmailIdOrGender(employeeDetails);
		
	}
	
	@RequestMapping("/filterby")
	public String filterEmployeeDetails(String filterdata ,Model model)
	{
		System.out.println(filterdata);
	   List<EmployeeDetails> filterEmployeeDetails=employeeService.filterEmployeeDetailsByUsingNameOrEmailIdOrGenderOrAddress(filterdata);
	   model.addAttribute("listOfEmployeeDetails", filterEmployeeDetails);
	   return "DisplayAllEmployeeDetails";
	}
	
	
}
