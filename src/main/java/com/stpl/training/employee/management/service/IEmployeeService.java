package com.stpl.training.employee.management.service;

import java.util.List;

import com.stpl.training.employee.management.model.Employee;

public interface IEmployeeService {
	public void addEmployee(Employee employee);

	public List<Employee> getAllEmployees();

	public Employee getEmployeeById(int id);

	public void updateEmployee(Employee employee);

	public void deleteEmployee(int id);

	public List<Employee> getAllEmployeesByFilter(String orderBy, String sortBy);
}
