/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import za.ac.tut.ejb.bl.HomeAffairsFacadeLocal;
import za.ac.tut.entity.HomeAffairs;
import za.ac.tut.exception.IdentificationCheckException;
import za.ac.tut.exception.InvalidIDException;

/**
 *
 * @author Future
 */
public class CaptureDetailServlet extends HttpServlet {
    @EJB
    private HomeAffairsFacadeLocal hfl;
   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        
        
        Long id = Long.parseLong(request.getParameter("id"));
        String name = request.getParameter("name");
        
        updateSession(session, id, name);
        
        
        RequestDispatcher disp = request.getRequestDispatcher("capture_id.jsp");
        disp.forward(request, response);
    }

    private void updateSession(HttpSession session, Long id, String name) {
        String empName = (String)session.getAttribute("empName");
        Long empID = (Long)session.getAttribute("id");
        
        empName = name;
        empID = id;
        session.setAttribute("empName", empName);
        session.setAttribute("empID", empID);
    }

   
}
