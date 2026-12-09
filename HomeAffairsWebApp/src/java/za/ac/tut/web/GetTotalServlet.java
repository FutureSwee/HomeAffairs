/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.ejb.bl.HomeAffairsFacadeLocal;

/**
 *
 * @author Future
 */
public class GetTotalServlet extends HttpServlet {
    @EJB
    private HomeAffairsFacadeLocal hfl;
   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        Long number = hfl.countIdCaptured(name);
        
        request.setAttribute("number", number);
        request.setAttribute("name", name);
        
        RequestDispatcher disp = request.getRequestDispatcher("get_total_outcome.jsp");
        disp.forward(request, response);
    }

}
