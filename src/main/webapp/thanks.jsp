<%--
  Created by IntelliJ IDEA.
  User: asus
  Date: 12/9/2026
  Time: 8:41 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>The SQLGateway</title>
    <link rel="stylesheet" href="style.css" type="text/css">
</head>
<body>
    <h1>Thanks for joining us</h1>
    <br>
    <p><b>Your information: </b></p>
    <label><b>Your Email: </b></label>
    ${user.email}
    <br>
    <label><b>Your First name: </b></label>
    ${user.firstName}
    <br>
    <label><b>Your Last name: </b></label>
    ${user.lastName}

<form action="emailList" method="post">
    <input type="hidden" name="action" value="join">
    <input type="submit" value="Back">
</form>
</body>
</html>
