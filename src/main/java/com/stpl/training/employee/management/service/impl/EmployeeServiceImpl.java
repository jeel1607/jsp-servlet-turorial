package com.stpl.training.employee.management.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.stpl.training.employee.management.constants.EmployeeConstants;
import com.stpl.training.employee.management.dao.IEmployeeDao;
import com.stpl.training.employee.management.dao.impl.EmployeeDaoImpl;
import com.stpl.training.employee.management.model.Employee;
import com.stpl.training.employee.management.service.IEmployeeService;

public class EmployeeServiceImpl implements IEmployeeService {
	private IEmployeeDao employeeDao = new EmployeeDaoImpl();

	@Override
	public void addEmployee(Employee employee) {
		if (employee.getFirstName() == null || employee.getFirstName().isEmpty()) {
			throw new IllegalArgumentException("First name cannot be empty");
		}
		if (employee.getEmail() == null || !employee.getEmail().contains(EmployeeConstants.AT)) {
			throw new IllegalArgumentException("Invalid email format");
		}

		employeeDao.addEmployee(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return employeeDao.getAllEmployees();
	}

	@Override
	public Employee getEmployeeById(int id) {
		if (id <= 0) {
			throw new IllegalArgumentException("Employee ID must be positive");
		}
		Employee employee = employeeDao.getEmployeeById(id);
		if (employee == null) {
			_logger.info(" No employee found with ID: " + id);
		}
		return employee;
	}

	@Override
	public void updateEmployee(Employee employee) {
		if (employee.getId() <= 0) {
			throw new IllegalArgumentException("Invalid employee ID");
		}
		employeeDao.updateEmployee(employee);
	}

	@Override
	public void deleteEmployee(int id) {
		if (id <= 0) {
			throw new IllegalArgumentException("Invalid employee ID");
		}
		employeeDao.deleteEmployee(id);
	}

	@Override
	public List<Employee> getAllEmployeesByFilter(String orderBy, String sortBy) {
		_logger.info("started getAllEmployeesByFilter frm service");
		return employeeDao.getAllEmployeesByFilter(orderBy, sortBy);
	}
     
	
	private static final Logger _logger = LoggerFactory.getLogger(EmployeeServiceImpl.class.getName());
}
