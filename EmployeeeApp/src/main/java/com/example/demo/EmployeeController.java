package com.example.demo;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
  @Autowired
  EmployeeService employeeService;
  @GetMapping("/getallemployees")
  public List<Employee> getAllEmployees() {
	  return employeeService.getAllEmployees();
  }
  
  public Employee getEmployeeById(@PathVariable int id) {
	  return employeeService.getEmployee(id);
  }
}
