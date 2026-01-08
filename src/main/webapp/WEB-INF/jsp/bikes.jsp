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
    <title>Bikes</title>
</head>
<body>

<h2>Search Bikes Results</h2>

<table border="1">
    <tr>
        <th>Bike Name</th>
        <th>Bike Color</th>
        <th>Bike Model</th>
    </tr>

    <c:forEach items="${bikes}" var="bike">
        <tr>
            <td>${bike.bikeName}</td>
            <td>${bike.bikeColor}</td>
            <td>${bike.bikeModel}</td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
