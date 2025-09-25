package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class EmployeeService {
 @Autowired
 EmployeeRepo employeeRepo;
 
 List<Employee> getAllEmployees() {
	 return employeeRepo.findAll();
 }
 
 Employee getEmployee(int id) {
	 return employeeRepo.findById(id).orElse(null);
 }
}
