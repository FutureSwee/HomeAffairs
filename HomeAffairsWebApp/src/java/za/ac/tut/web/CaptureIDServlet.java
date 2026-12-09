/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import za.ac.tut.ejb.bl.HomeAffairsFacadeLocal;
import za.ac.tut.exception.IdentificationCheckException;
import za.ac.tut.exception.InvalidIDException;

/**
 *
 * @author Future
 */
public class CaptureIDServlet extends HttpServlet {
    @EJB
    private HomeAffairsFacadeLocal hfl;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("idNum");
        HttpSession session = request.getSession();
        
        updateSession(session, id);
      
        RequestDispatcher disp = request.getRequestDispatcher("capture_details_outcome.jsp");
        disp.forward(request, response);
    }

    private void updateSession(HttpSession session, String id) {
        List<String> idNumbers = (List<String>) session.getAttribute("idNumbers");
        
        if(id != null && id.length() == 13){
            
           if(hfl.isValidID(id) == true){
               idNumbers.add(id);
           }
           else{
               throw new InvalidIDException("ID number provided is invalid.");
           }
        }
        else{
            throw new IdentificationCheckException("Invalid ID length!!.ID length should be 13 charaters long.");
        }
        
        session.setAttribute("idNumbers", idNumbers);
    }

    
}
