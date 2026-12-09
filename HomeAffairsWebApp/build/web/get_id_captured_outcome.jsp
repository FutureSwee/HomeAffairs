<%-- 
    Document   : get_id_captured_outcome
    Created on : 24 May 2025, 10:34:19 PM
    Author     : Future
--%>

<%@page import="java.util.Date"%>
<%@page import="java.util.List"%>
<%@page import="za.ac.tut.entity.HomeAffairs"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Get All Captured IDs Outcome Page</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <h1>Get all captured IDs outcome</h1>
        <%
            List<HomeAffairs> list = (List<HomeAffairs>)request.getAttribute("list");
        %>
        <p>
            Below is a list of all captured id's...
        </p>
        <table border="1">
            <thead>
                <tr>
                    <th>Employee ID</th>
                    <th>Name</th>
                    <th>ID Number</th>
                    <th>Date</th>
                </tr>
            </thead>
            <%
                for (int i = 0; i < list.size(); i++) {
                        HomeAffairs ha = list.get(i);
                        Long id = ha.getId();
                        String name = ha.getName();
                        List<String> idNum = ha.getIdNums();
                        Date date = ha.getCapturedDate();
                        %>
                        <tbody>
                            <tr>
                                <td><%=id%></td>
                                <td><%=name%></td>
                                <td>
                                    <ul>
                                        <%
                                            for (int x = 0; x < idNum.size(); x++) {
                                                    String idNumber = idNum.get(x);
                                                    %>
                                                    <li><%=idNumber%></li>
                                                    <%
                                                }
                                        %>
                                    </ul>
                                </td>
                                <td><%=date%></td>
                            </tr>
                        </tbody>
                        <%
                    }
            %>
        </table>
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
