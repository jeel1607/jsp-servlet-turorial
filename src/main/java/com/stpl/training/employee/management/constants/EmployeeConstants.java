package com.stpl.training.employee.management.constants;

public class EmployeeConstants {

	public static final String JDBC_DRIVER_NAME = "com.mysql.jdbc.Driver";
	public static final String JDBC_URL = "jdbc:mysql://localhost:3306/ems_db";
	public static final String JDBC_USER_NAME = "root";
	public static final String JDBC_PASSWORD = "root";

	// QUERIES
	public static final String ADDEMPLOYEE = "INSERT INTO employee (first_name, last_name, email, department) "
			+ "VALUES (?,?,?,?)";
	public static final String LISTEMPLOYEE = "SELECT * FROM employee";
	public static final String EMPLOYEEBYID = "SELECT * FROM employee WHERE id = ?";
	public static final String EMPLOYEEDELETE = "DELETE FROM employee WHERE id=?";
	public static final String EMPLOYEEUPDATE = "UPDATE employee SET first_name=?, last_name=?, email=?, department=? WHERE id=?";
	public static final String SEARCHEMPLOYEEBYFILTER = "SELECT * FROM employee ORDER BY ";

	// DB Fields
	public static final String D_FIRSTNAME = "first_name";
	public static final String D_LASTNAME = "last_name";

	// pojo fields
	public static final String EMPLOYEE_LIST = "employeeList";
	public static final String EMPLOYEE = "employee";
	public static final String M_ID = "id";
	public static final String M_FIRSTNAME = "firstName";
	public static final String M_LASTNAME = "lastName";
	public static final String EMAIL = "email";
	public static final String DEPARTMENT = "department";

	// actions
	public static final String ORDER_BY = "orderby";
	public static final String SORT_BY = "sortby";

	public static final String ACTION = "action";
	// path for jsp files
	public static final String EMPLOYEE_REGISTER_JSP = "employeeregister.jsp";
	public static final String EDIT_JSP = "employeeedit.jsp";
	public static final String LISTFILEPATH = "EmployeeController?action=list";
	public static final String WELCOMEPATH = "/EmployeeController?action=list";
	public static final String LISTJSPFILEPATH = "/employee-list.jsp";
	
	// characters
	public static final String SPACE = " ";
	public static final String AT = "@";
}
