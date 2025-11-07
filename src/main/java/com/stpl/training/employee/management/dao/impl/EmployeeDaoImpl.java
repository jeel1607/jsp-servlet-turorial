package com.stpl.training.employee.management.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.stpl.training.employee.management.connection.DBConnection;
import com.stpl.training.employee.management.constants.EmployeeConstants;
import com.stpl.training.employee.management.dao.IEmployeeDao;
import com.stpl.training.employee.management.model.Employee;

public class EmployeeDaoImpl implements IEmployeeDao {

	@Override
	public void addEmployee(Employee employee) {
		_logger.debug(EmployeeConstants.ADDEMPLOYEE);
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(EmployeeConstants.ADDEMPLOYEE)) {

			preparedStatement.setString(1, employee.getFirstName());
			preparedStatement.setString(2, employee.getLastName());
			preparedStatement.setString(3, employee.getEmail());
			preparedStatement.setString(4, employee.getDepartment());
			preparedStatement.executeUpdate();
			_logger.info("Employee added successfully!");
		} catch (Exception exception) {
			_logger.error("Error occurred at method addEmployee : " + exception.getMessage());
		}
	}

	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> employees = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(EmployeeConstants.LISTEMPLOYEE);
				ResultSet resultSet = preparedStatement.executeQuery()) {

			while (resultSet.next()) {
				Employee employee = new Employee(resultSet.getInt(EmployeeConstants.M_ID),
						resultSet.getString(EmployeeConstants.D_FIRSTNAME),
						resultSet.getString(EmployeeConstants.D_LASTNAME), resultSet.getString(EmployeeConstants.EMAIL),
						resultSet.getString(EmployeeConstants.DEPARTMENT));
				employees.add(employee);
			}

		} catch (Exception exception) {
			_logger.error("Error occurred at method getAllEmployees : " + exception.getMessage());
			}
		for (int i = 0; i < employees.size(); i++) {
			_logger.info(employees.get(i).toString());

		}

		return employees;
	}

	@Override
	public Employee getEmployeeById(int id) {
		Employee employee = null;

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(EmployeeConstants.EMPLOYEEBYID)) {

			preparedStatement.setInt(1, id);

			try (ResultSet resultSet = preparedStatement.executeQuery()) {
				if (resultSet.next()) {
					employee = new Employee(resultSet.getInt(EmployeeConstants.M_ID),
							resultSet.getString(EmployeeConstants.D_FIRSTNAME),
							resultSet.getString(EmployeeConstants.D_LASTNAME),
							resultSet.getString(EmployeeConstants.EMAIL),
							resultSet.getString(EmployeeConstants.DEPARTMENT));
				}
			}
		} catch (SQLException sqlException) {
			_logger.error("Error accured at updateEmployee: "+sqlException.getMessage());
		}
		_logger.info("Employee : " + employee.toString());
		return employee;
	}

	@Override
	public void updateEmployee(Employee employee) {
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(EmployeeConstants.EMPLOYEEUPDATE)) {

			preparedStatement.setString(1, employee.getFirstName());
			preparedStatement.setString(2, employee.getLastName());
			preparedStatement.setString(3, employee.getEmail());
			preparedStatement.setString(4, employee.getDepartment());
			preparedStatement.setInt(5, employee.getId());

			preparedStatement.executeUpdate();
			_logger.info("Employee updated successfully!");

		} catch (SQLException sqlException) {
			_logger.error("Error accured at updateEmployee: "+sqlException.getMessage());
		}
	}

	@Override
	public void deleteEmployee(int id) {
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(EmployeeConstants.EMPLOYEEDELETE)) {

			preparedStatement.setInt(1, id);
			preparedStatement.executeUpdate();
			_logger.info("Employee deleted successfully!");

		} catch (SQLException sqlException) {
			_logger.error("Error accured at deleteEmployee"+sqlException.getMessage());
		}
	}

	@Override
	public List<Employee> getAllEmployeesByFilter(String orderBy, String sortby) {
		System.out.println("started listEmployeeOnFilter from Dao");
		List<Employee> employees = new ArrayList<>();
		String query = EmployeeConstants.SEARCHEMPLOYEEBYFILTER + orderBy + EmployeeConstants.SPACE + sortby;
		_logger.info("query for getAllEmployeesByFilter => " + query);

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(query);
				ResultSet resultSet = preparedStatement.executeQuery();) {

			while (resultSet.next()) {
				Employee employee = new Employee(resultSet.getInt(EmployeeConstants.M_ID),
						resultSet.getString(EmployeeConstants.D_FIRSTNAME),
						resultSet.getString(EmployeeConstants.D_LASTNAME), resultSet.getString(EmployeeConstants.EMAIL),
						resultSet.getString(EmployeeConstants.DEPARTMENT));
				employees.add(employee);
			}
			for (int i = 0; i < employees.size(); i++) {
				_logger.info(employees.get(i).toString());
			}

		} catch (SQLException sqlException) {
			_logger.error("Error accured at getAllEmployeesByFilter"+sqlException.getMessage());
		} catch (Exception exception) {
			_logger.error("Error accured at getAllEmployeesByFilter"+exception.getMessage()); 
		}
		return employees;
	}

	private static final Logger _logger = LoggerFactory.getLogger(EmployeeDaoImpl.class.getName());
}
