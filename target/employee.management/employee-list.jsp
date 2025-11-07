<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Employee Management  Application</title>
</head>
<body>
    <center>
        <h1>Employee Management</h1>
        <h2>
			<a href="EmployeeController?action=new">Add New Employee</a>
			&nbsp;&nbsp;&nbsp;
			<a href="EmployeeController?action=list">List All Employee</a>
        </h2>
    </center>
	<form method="post" action="EmployeeController?action=search">
	        <div align="center">
	            Order by:
	            <select name="orderby">
	                <option value="first_name">First Name</option>
	                <option value="last_name">Last Name</option>
	                <option value="email">Email</option>
	                <option value="department">Department</option>
	            </select>

	            Sort by:
	            <select name="sortby">
	                <option value="asc">Ascending</option>
	                <option value="desc">Descending</option>
	            </select>

	            <input type="submit" value="Apply Filters">
	        </div>
	    </form>
		
    <div align="center">
        <table border="1" cellpadding="5">
            <caption><h2>List of employees</h2></caption>
            <tr>
                <th>ID</th>
                <th>FirstName </th>
                <th>LastName</th>
                <th>Email</th>
                <th>Department</th>
				<th>Actions</th>
            </tr>
			<c:forEach var="employee" items="${employeeList}">
			    <tr>
			        <td><c:out value="${employee.id}" /></td>
			        <td><c:out value="${employee.firstName}" /></td>
			        <td><c:out value="${employee.lastName}" /></td>
			        <td><c:out value="${employee.email}" /></td>
			        <td><c:out value="${employee.department}" /></td>
			        <td>
			            <a href="EmployeeController?action=edit&id=${employee.id}">Edit</a>
			            &nbsp;&nbsp;&nbsp;&nbsp;
			            <a href="EmployeeController?action=delete&id=${employee.id}">Delete</a>
			        </td>
			    </tr>
			</c:forEach>
        </table>
    </div>   
</body>
</html>