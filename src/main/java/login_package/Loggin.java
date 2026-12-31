/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package login_package;

import database_layer_package.DAO_Class;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;


/**
 *
 * @author RSS - Siphelele
 */
@WebServlet("/login")
public class Loggin extends HttpServlet {

    

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        String email  = request.getParameter("email");
        String password = request.getParameter("password");
        
        //validate the inputs from the user
        if(email.trim() == null || password == null){
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "email required");
            return;
        }
        if(email.trim().isEmpty() || password.isEmpty()){
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "password required");
            return;
        }
        //call that login method inside the servlet
        DAO_Class dao = new DAO_Class();
        
        //this method return false when login failed
        boolean ok = dao.login(email, password);
        
        if(ok){
        //create a ssession
        HttpSession session = request.getSession();
        request.changeSessionId();
        
        session.setAttribute("loginSuccess", "success");
        response.sendRedirect("Dashboard.jsp");
        }else{
        
        request.setAttribute("loginFailed", "invalid email or password");
        request.getRequestDispatcher("Login.jsp").forward(request, response);
        
        }
        
        
        
    }
    
    
}
