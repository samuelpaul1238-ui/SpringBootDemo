package com.poc.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.poc.demo.model.Employee;
import com.poc.demo.service.EmployeeService;

@RestController
@RequestMapping("demoapp")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping("employees")
	public List<Employee> getAllEmployees() {
		return employeeService.getAllEmployees();
	}
	
	@PostMapping("employee")
	public Employee addEmployee(@RequestBody Employee employee) {
		return employeeService.saveEmployee(employee);
	}
	
	@GetMapping("employee/{id}")
	public Employee findEmployee(@PathVariable int id) {
		return employeeService.findEmployee(id);
	}
	
	@PutMapping("employee/{id}")
	public Employee updateEmployee(@RequestBody Employee employee, @PathVariable int id) {
		return employeeService.updateEmployee(employee, id);
	}
	
	@DeleteMapping("employee/{id}")
	public String deleteEmployee(@PathVariable int id) {
		return employeeService.deleteEmployee(id);
	}
	
	@PatchMapping("employee/{id}/hobbies")
	public String patchEmployee(@RequestBody Map<String, List<String>> updates, @PathVariable int id) {
		return employeeService.patchEmployeeHobbies(updates, id);
	}

}
