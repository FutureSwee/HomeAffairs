<%-- 
    Document   : login
    Created on : 24 May 2025, 6:51:18 PM
    Author     : Future
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login Page</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <h1>Login</h1>
        <p>
            Enter your login details below to start the session.
        </p>
        <form action="j_security_check" method="POST">
            <table border="0">
                
                <tbody>
                    <tr>
                        <td>Username: </td>
                        <td> <input type="text" name="j_username" required="" /> </td>
                    </tr>
                     <tr>
                        <td>Password: </td>
                        <td><input type="text" name="j_password" required="" /></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td><input type="submit" Value="LOGIN" /></td>
                    </tr>
                </tbody>
            </table>

        </form>
    </body>
</html>
