<%-- 
    Document   : session_started
    Created on : 24 May 2025, 7:19:40 PM
    Author     : Future
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Session Started Page</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <h1>Session Started</h1>
        <%
            String comp = pageContext.getServletContext().getInitParameter("comp");
        %>
        <p>
            Hi <b><%=comp%></b> here please click <a href="menu.html">here</a> to go to menu.
        </p>
    </body>
</html>
