	<%@ page language="java" contentType="text/html; charset=UTF-8"
	    pageEncoding="UTF-8"%>
	<!DOCTYPE html>
	<html>
	<head>
	<meta charset="UTF-8">
	<title>profile Page</title>
	</head>
	<body>
		<h1> Welcome User ${user.username} Here you can explore your account details  </h1>
		<h2> UserName: ${user.username }</h2>
		<h2> Gender: ${user.gender }</h2>
		<h2> Age: ${user.age }</h2>
		<h2> Address: ${user.address }</h2>
		<h2> Email: ${user.email }</h2>
	</body>
	</html>