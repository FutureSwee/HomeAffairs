/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import za.ac.tut.ejb.bl.HomeAffairsFacadeLocal;
import za.ac.tut.entity.HomeAffairs;

/**
 *
 * @author Future
 */
public class CaptureEmpDetailsServlet extends HttpServlet {
    @EJB
    private HomeAffairsFacadeLocal hfl;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
        
        HttpSession session = request.getSession();
        
        updateSession(session);
        
        RequestDispatcher disp = request.getRequestDispatcher("emp_details_captured.jsp");
        disp.forward(request, response);
        
    }
    
     private void updateSession(HttpSession session) {
        List<String> idNumbers = (List<String>)session.getAttribute("idNumbers");
        String empName = (String)session.getAttribute("empName");
        Long empID = (Long)session.getAttribute("empID");
        
        HomeAffairs ha = createHomeAffairs(idNumbers, empName, empID);
        hfl.create(ha);
        
    }

    private HomeAffairs createHomeAffairs(List<String> idNumbers, String empName, Long empID) {
        HomeAffairs h = new HomeAffairs();
        
        h.setCapturedDate(new Date());
        h.setId(empID);
        h.setIdNum(idNumbers);
        h.setName(empName);
        
        return h;
    }

}
