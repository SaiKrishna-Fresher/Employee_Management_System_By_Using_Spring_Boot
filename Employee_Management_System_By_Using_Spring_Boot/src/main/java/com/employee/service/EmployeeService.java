package com.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.dao.EmployeeDAO;
import com.employee.dto.EmployeeDetailsDTO;
import com.employee.entity.EmployeeDetails;
@Service
public class EmployeeService 
{
	@Autowired
    private  EmployeeDAO employeeDAO;
	
	public void employeeRegistration(EmployeeDetailsDTO employeeDetailsDTO)
	{
		EmployeeDetails employeeDetails = new EmployeeDetails();
		employeeDetails.setEmpName(employeeDetailsDTO.getEmpName());
		employeeDetails.setEmailId(employeeDetailsDTO.getEmailId());
		employeeDetails.setAddress(employeeDetailsDTO.getAddress());
		employeeDetails.setDeptNo(employeeDetailsDTO.getDeptNo());
		employeeDetails.setGender(employeeDetailsDTO.getGender());
		employeeDetails.setMobileNumber(employeeDetailsDTO.getMobileNumber());
		employeeDetails.setSalary(employeeDetailsDTO.getSalary());
		employeeDAO.insertEmployeeDetails(employeeDetails);
	}
	
    public List<EmployeeDetails> getAllEmployeeDetails()
    {
	      List<EmployeeDetails> allEmployeeDetails=employeeDAO.selectAllEmployeeDetails();
	      
	      if(allEmployeeDetails.isEmpty())
	      {
	    	  //thorw exception
	    	  return null;
	      }
	      else
	      {
	    	  return allEmployeeDetails;
	      }
    }
    
    public boolean deleteEmployeeDetailsByUsingId(int empId)
    {
    	return employeeDAO.deleteEmployeeDetailsByUsingId(empId);
    }
    
    public EmployeeDetails selectEmployeeDetailsByUsingId(int empId)
    {
    	 return employeeDAO.selectEmployeeDetailsByUsingId(empId);
    }
    
    public int updateEmployeeNameOrAddressOrSalaryOrEmailIdOrGender(EmployeeDetails employeeDetails)
    {
    	return employeeDAO.updateEmployeeNameOrAddressOrSalaryOrEmailIdOrGender( employeeDetails);
    }
    
    public List<EmployeeDetails>  filterEmployeeDetailsByUsingNameOrEmailIdOrGenderOrAddress(String filterdata)
    {
    	List<EmployeeDetails> list
    	=employeeDAO.filterEmployeeDetailsByUsingNameOrEmailIdOrGenderOrAddress(filterdata);
    	
    	if(!list.isEmpty())
    	{
    		return list;
    	}
    	else
    	{
    		//throw exception
    		return null;
    	}
    }
	
}
