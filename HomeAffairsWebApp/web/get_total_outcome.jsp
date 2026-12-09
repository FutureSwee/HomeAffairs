<%-- 
    Document   : get_total_outcome
    Created on : 24 May 2025, 10:51:28 PM
    Author     : Future
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Get Total Number Of Captured IDs Page</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <h1>Get total number of captured IDs</h1>
        <%
            Long number = (Long)request.getAttribute("number");
            String name = (String)request.getAttribute("name");
        %>
        <p>
            The total number of  IDs captured by <b><%=name%></b> is <b><%=number%></b>
        </p>
        <p>
            Select one of options below:
            <br>
            <ul>
                <li><a href="menu.html">Menu page.</a></li>
                <li><a href="LogoutServlet.do">Logout.</a></li>
            </ul>
        </p>
    </body>
</html>
