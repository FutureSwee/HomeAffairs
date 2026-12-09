/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.ejb.bl.HomeAffairsFacadeLocal;
import za.ac.tut.entity.HomeAffairs;

/**
 *
 * @author Future
 */
public class GetIDCapturedServlet extends HttpServlet {
    @EJB
    private HomeAffairsFacadeLocal hfl;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<HomeAffairs> list = hfl.findAll();
        request.setAttribute("list", list);
        
        RequestDispatcher disp = request.getRequestDispatcher("get_id_captured_outcome.jsp");
        disp.forward(request, response);
    }
}
