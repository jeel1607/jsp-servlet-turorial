<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Edit Employee</title>
</head>
<body>
    <center>
        <h1>Edit Employee</h1>
        <h2>
            <a href="EmployeeController?action=new">Add New Employee</a>
            &nbsp;&nbsp;&nbsp;
            <a href="EmployeeController?action=list">List All Employees</a>
        </h2>
    </center>

    <div align="center">
        <form action="EmployeeController?action=update" method="post">
            <input type="hidden" name="id" value="${employee.id}" />

            <table border="1" cellpadding="5">
                <tr>
                    <th>First Name:</th>
                    <td>
                        <input type="text" name="firstName" value="${employee.firstName}" />
                    </td>
                </tr>
                <tr>
                    <th>Last Name:</th>
                    <td>
                        <input type="text" name="lastName" value="${employee.lastName}" />
                    </td>
                </tr>
                <tr>
                    <th>Email:</th>
                    <td>
                        <input type="text" name="email" value="${employee.email}" />
                    </td>
                </tr>
                <tr>
                    <th>Department:</th>
                    <td>
                        <select name="department">
                            <option ${employee.department == 'HR' ? 'selected' : ''}>HR</option>
                            <option ${employee.department == 'Marketing' ? 'selected' : ''}>Marketing</option>
                            <option ${employee.department == 'Developer' ? 'selected' : ''}>Developer</option>
                            <option ${employee.department == 'QA' ? 'selected' : ''}>QA</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td colspan="2" align="center">
                        <input type="submit" value="Update Employee" />
                    </td>
                </tr>
            </table>
        </form>
    </div>
</body>
</html>
