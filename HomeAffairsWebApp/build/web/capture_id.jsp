<%-- 
    Document   : capture_id
    Created on : 25 May 2025, 8:02:25 PM
    Author     : Future
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Capture Id Menu Page</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <h1>Capture ID Menu</h1>
        <%
            String name = (String)session.getAttribute("empName");
            String compName = pageContext.getServletContext().getInitParameter("comp");
        %>
        <p>
            Hi <b><%=name%></b>, <b><%=compName%></b> again.
            <br>
            Please capture an id number below:
        </p>
        <form action="CaptureIDServlet.do" method="POST">
            <table border="0">
                
                <tbody>
                    <tr>
                        <td>ID</td>
                        <td><input type="text" name="idNum" required=""/></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td> <input type="submit" value="ENTER" /> </td>
                    </tr>
                </tbody>
            </table>

        </form>
    </body>
</html>
