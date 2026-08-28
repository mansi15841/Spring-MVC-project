<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update User</title>
</head>

<body>

<h2>Update User</h2>

<form action="${pageContext.request.contextPath}/updateUser/${user.userId}"
      method="post">

    <label>Username</label>
    <input type="text" name="username" value="${user.username}">
    <br><br>

    <label>Password</label>
    <input type="password" name="password" value="${user.password}">
    <br><br>

    <label>Gender</label>
    <input type="text" name="gender" value="${user.gender}">
    <br><br>

    <label>Age</label>
    <input type="number" name="age" value="${user.age}">
    <br><br>

    <label>Address</label>
    <textarea name="address">${user.address}</textarea>
    <br><br>

    <label>Email</label>
    <input type="email" name="email" value="${user.email}">
    <br><br>

    <button type="submit">Update</button>

</form>

</body>
</html>