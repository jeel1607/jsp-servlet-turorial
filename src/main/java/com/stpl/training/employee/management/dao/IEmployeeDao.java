package com.stpl.training.employee.management.dao;

import java.util.List;

import com.stpl.training.employee.management.model.Employee;

public interface IEmployeeDao {
	public void addEmployee(Employee employee);

	public List<Employee> getAllEmployees();

	public Employee getEmployeeById(int id);

	public void updateEmployee(Employee employee);

	public void deleteEmployee(int id);

	public List<Employee> getAllEmployeesByFilter(String orderBy, String sortby);
}
