
package com.employee.exception;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class EmplyeeExceptionHandler 
{
	//@ResponseBody
	@ExceptionHandler(MethodArgumentNotValidException.class)
   public String MethodArgumentNotValidException(MethodArgumentNotValidException invalidException , Model model) 
   {
	   Map<String, String> map= new HashMap<String, String>();
	   invalidException.getBindingResult().getFieldErrors().forEach(error ->{
		   map.put(error.getField(), error.getDefaultMessage());
	   });
	   model.addAttribute("invalidmsg", map);
		return "forward:/registrationPage";

   }
	
	@ExceptionHandler(NoSuchElementException.class)
	public String noSuchElementException()
	{
		return "No Data Found";
	}
}
