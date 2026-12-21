/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package sign_package;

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
@WebServlet("/sign-in")
public class Sign_in extends HttpServlet {

    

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
        
        String first_name = request.getParameter("username");
        String last_name = request.getParameter("lastname");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        //Database layer = check validation for each text field
        if(first_name == null || first_name.isEmpty()){
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "first name required.");
            return;
        }
        if(last_name == null || last_name.isEmpty()){
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "last name required");
            return;
        }
        if(email == null || !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")){
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid email address");
            return;
        }
        if(password.length() < 8 || !password.matches(".*[A-Za-z].*") || !password.matches(".*\\d.*")){
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, " \"Password must contain at least 8 characters, a letter, and a digit.\"");
            return;
        }
        
        DAO_Class data = new DAO_Class();
        
        try{
        boolean ok = data.register(first_name, last_name, email, password);
        
        HttpSession session = request.getSession();
        /*
        Session management:
        1. creat a session
        2.Store a message that will display everytime user successfuly 
        registered 
        */
        if(ok){
        session.setAttribute("SuccessMassage", "You are successfuly registered, please login");
        //redirect user to login page
        response.sendRedirect("Login.jsp");
        }else{
            session.setAttribute("errorMsg", "Registration failed or user already exist");
            response.sendRedirect("sign_in.jsp");
        }
        
        }catch(Exception e){
            e.printStackTrace();
        }
        
        
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
