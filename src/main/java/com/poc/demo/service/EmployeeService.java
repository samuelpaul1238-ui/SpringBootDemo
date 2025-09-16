package com.poc.demo.service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.poc.demo.model.Employee;
import com.poc.demo.repo.EmployeeRepo;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepo employeeRepo;

	public List<Employee> getAllEmployees() {
		return employeeRepo.findAll();
	}

	public Employee saveEmployee(Employee employee) {
		return employeeRepo.save(employee);
	}

	public Employee findEmployee(int id) {
		return employeeRepo.findById(id).get();
	}

	public Employee updateEmployee(Employee employee, int id) {
		Employee employeeFromDB = employeeRepo.findById(id).orElse(new Employee());
		if(Objects.nonNull(employeeFromDB)) {
			if(StringUtils.hasText(employee.getName())) {
				employeeFromDB.setName(employee.getName());
			}
			
			if(StringUtils.hasText(employee.getShift())) {
				employeeFromDB.setShift(employee.getShift());
			}
			
			if(StringUtils.hasText(employee.getLocation())) {
				employeeFromDB.setLocation(employee.getLocation());
			}
			
			if(Objects.nonNull(employee.getHobbies())) {
				employeeFromDB.setHobbies(employee.getHobbies());
			}
		}
		
		return employeeRepo.save(employeeFromDB);
	}

	public String deleteEmployee(int id) {
		employeeRepo.deleteById(id);
		return "Delete successfully";
	}

	public String patchEmployeeHobbies(Map<String, List<String>> updates, int id) {
		Employee employeeDb = employeeRepo.findById(id).orElse(new Employee());
		if(employeeDb.getId() == null) {
			return "Invalid Employee";
		} else {
			if(updates.containsKey("hobbies")) {
				employeeDb.setHobbies(updates.get("hobbies"));
				employeeRepo.save(employeeDb);
			} else {
				return "Invalid update key in the patch";
			}
		}
		return "Patched successfully";
	}

}
