package com.employee.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.employee.entity.EmployeeDetails;
import com.employee.repository.EmployeeRepository;

/*@Repository is used to specify the class is used to perfrom the crud operations
 * by depending on the repository
 * -> and also used to create the bean for the DAO classes*/
@Repository
public class EmployeeDAO 
{
	@Autowired
    EmployeeRepository employeeRepository;
	
	public EmployeeDetails insertEmployeeDetails(EmployeeDetails employeeDetails)
	{
		/* insertion */
		EmployeeDetails save = employeeRepository.save(employeeDetails);
		return save;
		
		/* save(s entity argument) mathod present in repository which is used to save entity class object 
		 * into the database permanently and also it will returns the entity class object.*/
	}
	
	public List<EmployeeDetails> selectAllEmployeeDetails() 
	{
		return employeeRepository.findAll();

	}
	
	public boolean deleteEmployeeDetailsByUsingId(int empId)
	{
		employeeRepository.deleteById(empId);
		return true;
	}
	
	public EmployeeDetails selectEmployeeDetailsByUsingId(int empId)
	{
		/*selection*/
		EmployeeDetails employeeDetails=employeeRepository.findById(empId).get();
		return employeeDetails;
	}
	
	public int updateEmployeeNameOrAddressOrSalaryOrEmailIdOrGender(EmployeeDetails employeeDetails)
	{
		return employeeRepository.updateEmployeeNameOrAddressOrSalaryOrEmailIdOrGender(employeeDetails.getEmpName(), employeeDetails.getEmailId(), employeeDetails.getMobileNumber(), employeeDetails.getAddress(), employeeDetails.getSalary(),employeeDetails.getDeptNo() ,employeeDetails.getGender(),employeeDetails.getEmpId());
	}
	
	public List<EmployeeDetails> filterEmployeeDetailsByUsingNameOrEmailIdOrGenderOrAddress(String filterdata)
	{
	  return employeeRepository.getByEmpNameOrEmailIdOrGenderOrAddress(filterdata, filterdata, filterdata, filterdata);
	}

	
}
