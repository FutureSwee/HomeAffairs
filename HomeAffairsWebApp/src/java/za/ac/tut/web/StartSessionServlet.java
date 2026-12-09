/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import com.sun.xml.rpc.processor.modeler.j2ee.xml.paramValueType;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.jsp.PageContext;

/**
 *
 * @author Future
 */
public class StartSessionServlet extends HttpServlet {

    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            
            HttpSession session = request.getSession(true);
            initializeSession(session);
            
            RequestDispatcher disp = request.getRequestDispatcher("session_started.jsp");
            disp.forward(request, response);
        }

    private void initializeSession(HttpSession session) {
        List<String> idNumbers = new ArrayList<>();
        Long empID = null;
        String empName = "";
        
        session.setAttribute("idNumbers", idNumbers);
        session.setAttribute("empName", empName);
        session.setAttribute("empID", empID);
        
        
    }

}
