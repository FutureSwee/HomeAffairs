<%-- 
    Document   : id_number_exception
    Created on : 24 May 2025, 11:08:15 PM
    Author     : Future
--%>

<%@page contentType="text/html" isErrorPage="true" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Exception Page</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <h1 class="error-heading">Exception</h1>
        <%
            String message = exception.getMessage();
        %>
        <p class="error">
            Error message --><b><%=message%></b>
        </p>
        <p>
            Select one of options below:
            <br>
            <ul>
                <li><a href="capture_id.jsp">Add another id number.</a></li>
                <li><a href="LogoutServlet.do">Logout.</a></li>
            </ul>
        </p>
    </body>
</html>
