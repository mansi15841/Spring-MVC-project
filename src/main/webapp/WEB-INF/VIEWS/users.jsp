<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Users</title>
</head>

<body>

<h2>All Users</h2>

<table border="1">

    <tr>
        <th>ID</th>
        <th>Username</th>
        <th>Gender</th>
        <th>Age</th>
        <th>Address</th>
        <th>Email</th>
        <th>Action</th>
    </tr>

    <c:forEach var="user" items="${users}">

        <tr>

            <td>${user.userId}</td>
            <td>${user.username}</td>
            <td>${user.gender}</td>
            <td>${user.age}</td>
            <td>${user.address}</td>
            <td>${user.email}</td>

            <td>

                <a href="${pageContext.request.contextPath}/updateUser/${user.userId}">
                    Update
                </a>

                <form action="${pageContext.request.contextPath}/deleteUser/${user.userId}"
                      method="post"
                      style="display:inline;">

                    <button type="submit">Delete</button>

                </form>

            </td>

        </tr>

    </c:forEach>

</table>

</body>
</html>