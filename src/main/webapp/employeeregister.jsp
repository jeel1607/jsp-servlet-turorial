<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Employee Management Application</title>
</head>
<body>
    <center>
        <h1>Employee Management</h1>
        <h2>
            <a href="EmployeeController?action=new">Add New Employee</a>
            &nbsp;&nbsp;&nbsp;
            <a href="EmployeeController?action=list">List All Employees</a>
        </h2>
    </center>

    <div align="center">
        <c:choose>
            <c:when test="${employee != null}">
                <form action="EmployeeController?action=update" method="post">
                    <input type="hidden" name="id" value="${employee.id}" />
            </c:when>
            <c:otherwise>
                <form action="EmployeeController?action=insert" method="post">
            </c:otherwise>
        </c:choose>

        <table border="1" cellpadding="5">
            <caption>
                <h2>
                    <c:if test="${employee != null}">Edit Employee</c:if>
                    <c:if test="${employee == null}">Add New Employee</c:if>
                </h2>
            </caption>

            <tr>
                <th>First Name:</th>
                <td><input type="text" name="firstName" value="${employee.firstName}" /></td>
            </tr>
            <tr>
                <th>Last Name:</th>
                <td><input type="text" name="lastName" value="${employee.lastName}" /></td>
            </tr>
            <tr>
                <th>Email:</th>
                <td><input type="text" name="email" value="${employee.email}" /></td>
            </tr>
            <tr>
                <th>Department:</th>
                <td>
                    <select name="department">
                        <option>HR</option>
                        <option>Marketing</option>
                        <option>Developer</option>
                        <option>QA</option>
                    </select>
                </td>
            </tr>
            <tr>
                <td colspan="2" align="center">
                    <input type="submit" value="Save" />
                </td>
            </tr>
        </table>
        </form>
    </div>
</body>
</html>
