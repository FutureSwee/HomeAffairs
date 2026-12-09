<%-- 
    Document   : capture_details_outcome
    Created on : 24 May 2025, 10:22:44 PM
    Author     : Future
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Capture Details Outcome Page</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <h1>Capture details outcome</h1>
        <p>
            ID number passed validation and was added.
        </p>
        <p>
            Select one of options below:
            <br>
            <ul>
                <li><a href="capture_id.jsp">Add another id number.</a></li>
                <li><a href="CaptureEmpDetailsServlet.do">Add captured details.</a></li>
                <li><a href="LogoutServlet.do">Logout.</a></li>
            </ul>
        </p>
    </body>
</html>
