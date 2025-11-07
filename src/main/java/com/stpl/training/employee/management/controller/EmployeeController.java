package com.stpl.training.employee.management.controller;

import java.io.IOException;

import java.math.BigDecimal;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.stpl.training.employee.management.constants.EmployeeConstants;
import com.stpl.training.employee.management.model.Employee;
import com.stpl.training.employee.management.service.IEmployeeService;
import com.stpl.training.employee.management.service.impl.EmployeeServiceImpl;

@WebServlet(EmployeeConstants.WELCOMEPATH)
public class EmployeeController extends HttpServlet {
	private IEmployeeService service = new EmployeeServiceImpl();

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter(EmployeeConstants.ACTION);
		_logger.info("action -=== " + action);
		if (action == null) {
			action = "list"; // default action
		}

		switch (action) {
		case "new":
			showNewForm(request, response);
			break;

		case "insert":
			addNewEmployee(request, response);
			break;

		case "edit":
			showEditForm(request, response);
			break;

		case "update":
			updateEmployee(request, response);
			break;

		case "search":
			listEmployeeOnFilter(request, response);
			break;

		case "delete":
			deleteEmployee(request, response);
			break;

		case "list":
		default:
			listEmployee(request, response);
			break;
		}

	}

	private void deleteEmployee(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		_logger.info(":: DeleteEmployee method START :: ");
		int id = Integer.parseInt(request.getParameter(EmployeeConstants.M_ID));
		service.deleteEmployee(id);
		response.sendRedirect(EmployeeConstants.LISTFILEPATH);
		_logger.info(":: DeleteEmployee method END :: ");

	}

	private void updateEmployee(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		_logger.info(":: UpdateEmployee method START :: ");
		int id = Integer.parseInt(request.getParameter(EmployeeConstants.M_ID));
		String firstName = request.getParameter(EmployeeConstants.M_FIRSTNAME);
		String lastName = request.getParameter(EmployeeConstants.M_LASTNAME);
		String email = request.getParameter(EmployeeConstants.EMAIL);
		String department = request.getParameter(EmployeeConstants.DEPARTMENT);

		Employee employee = new Employee(id, firstName, lastName, email, department);
		service.updateEmployee(employee);

		response.sendRedirect(EmployeeConstants.LISTFILEPATH);
		_logger.info(":: UpdateEmployee method END :: ");
	}

	private void showEditForm(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		_logger.info(":: ShowEditForm method START :: ");

		int id = Integer.parseInt(request.getParameter(EmployeeConstants.M_ID));
		Employee existingEmployee = service.getEmployeeById(id);

		if (existingEmployee == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND, "Employee not found with ID: " + id);
			return;
		}

		request.setAttribute(EmployeeConstants.EMPLOYEE, existingEmployee);
		RequestDispatcher dispatcher = request.getRequestDispatcher(EmployeeConstants.EDIT_JSP);
		dispatcher.forward(request, response);
		_logger.info(":: ShowEditForm method END :: ");
	}

	private void showNewForm(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		_logger.info(":: ShowNewForm method START :: ");
		RequestDispatcher dispatcher = request.getRequestDispatcher(EmployeeConstants.EMPLOYEE_REGISTER_JSP);
		dispatcher.forward(request, response);
		_logger.info(":: ShowNewForm method END :: ");
	}

	private void listEmployee(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		_logger.info(":: listEmployee method START :: ");
		List<Employee> employeeList = service.getAllEmployees();
		request.setAttribute(EmployeeConstants.EMPLOYEE_LIST, employeeList);

		request.getRequestDispatcher(EmployeeConstants.LISTJSPFILEPATH).forward(request, response);
		_logger.info(":: listEmployee method END :: ");
	}

	private void listEmployeeOnFilter(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		_logger.info(":: listEmployeeOnFilter method START :: ");

		String orderBy = request.getParameter(EmployeeConstants.ORDER_BY);
		String sortBy = request.getParameter(EmployeeConstants.SORT_BY);
		_logger.info("orderBy : " + orderBy);
		_logger.info("sortBy " + sortBy);
		List<Employee> employeeList = service.getAllEmployeesByFilter(orderBy, sortBy);
		_logger.info("Employee List : " + employeeList);
		request.setAttribute(EmployeeConstants.EMPLOYEE_LIST, employeeList);
		request.getRequestDispatcher(EmployeeConstants.LISTJSPFILEPATH).forward(request, response);
		_logger.info(":: listEmployeeOnFilter method END :: ");
	}

	private void addNewEmployee(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		_logger.info(":: addNewEmployee method START :: ");
		String firstName = request.getParameter(EmployeeConstants.M_FIRSTNAME);
		String lastName = request.getParameter(EmployeeConstants.M_LASTNAME);
		String email = request.getParameter(EmployeeConstants.EMAIL);
		String department = request.getParameter(EmployeeConstants.DEPARTMENT);

		if (firstName == null || lastName == null || email == null || department == null) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing required fields.");
			return;
		}
		Employee employee = new Employee(BigDecimal.ZERO.intValue(), firstName, lastName, email, department);
		_logger.info(employee.toString());
		service.addEmployee(employee);

		response.sendRedirect(EmployeeConstants.LISTFILEPATH);
		_logger.info(":: addNewEmployee method END :: ");
	}

	private static final Logger _logger = LoggerFactory.getLogger(EmployeeController.class.getName());

}
