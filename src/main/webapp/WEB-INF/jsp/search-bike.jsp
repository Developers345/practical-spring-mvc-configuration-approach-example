<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         isELIgnored="false" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Search Bikes</title>
</head>
<body>

<h2>Search Bikes</h2>

<form id="form-1"
      action="${pageContext.request.contextPath}/dosearch-bikes.htm"
      method="get">

    Bike Name :
    <input type="text" name="bikeName"/><br/>

    <input type="submit" value="Search"/>
</form>

</body>
</html>
