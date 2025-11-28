package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.employee.entity.EmployeeDetails;

import jakarta.transaction.Transactional;

public interface EmployeeRepository extends JpaRepository<EmployeeDetails, Integer>
{
    @Modifying
    @Transactional
    @Query("delete from EmployeeDetails emp where emp.empId=?1")
    int deleteByEmpId(int empId);
    
    
    
    @Modifying
    @Transactional
    @Query("update EmployeeDetails emp set emp.empName=?1,emp.emailId=?2,emp.mobileNumber=?3,"
    		+ "emp.address=?4,emp.salary=?5,emp.deptNo=?6,emp.gender=?7 where emp.empId=?8")
    int updateEmployeeNameOrAddressOrSalaryOrEmailIdOrGender(String name,String emailId,long mobileNumber,String address,double salary,int deptNo,String gender,int empid);
    
    /* for selection we use getBy ,findBy ,searchBy etc*/
   List<EmployeeDetails> getByEmpNameOrEmailIdOrGenderOrAddress(String empname,String emailid,String gender,String address);
}
