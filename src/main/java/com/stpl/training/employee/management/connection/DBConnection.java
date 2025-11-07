package com.stpl.training.employee.management.connection;

import java.sql.Connection;
import java.sql.DriverManager;

import com.stpl.training.employee.management.constants.EmployeeConstants;

public class DBConnection {

	public static Connection getConnection() {
		Connection connection = null;
		try {
			Class.forName(EmployeeConstants.JDBC_DRIVER_NAME);
			connection = DriverManager.getConnection(EmployeeConstants.JDBC_URL, EmployeeConstants.JDBC_USER_NAME,
					EmployeeConstants.JDBC_PASSWORD);
		} catch (Exception exception) {
			exception.printStackTrace();
		}
		return connection;
	}
}
