/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.servlet;

import in.gadgethub1.dao.implement.UserDaoImpl;
import in.gadgethub1.pojo.UserPojo;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author DELL
 */
public class RegistrationServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {

            String name = (String) request.getParameter("name");
            String email = (String) request.getParameter("email");
            String address = (String) request.getParameter("address");
            String mobile = (String) request.getParameter("mobile");
            String strPincode = (String) request.getParameter("pin");
            String password = (String) request.getParameter("password");
            String confPass = (String) request.getParameter("confpass");
            int pincode = 0;
            String message = "Registration Failed";
            if (mobile.length() != 10) {
                message = "Please enter 10 digits mobile No";
                RequestDispatcher rd = request.getRequestDispatcher("register.jsp");
                request.setAttribute("message", message);
                rd.forward(request, response);
                return;
            }
            if (strPincode.length() != 6) {
                message = "Please enter 6 digits pincode ";
                RequestDispatcher rd = request.getRequestDispatcher("register.jsp");
                request.setAttribute("message", message);
                rd.forward(request, response);
                return;
            }

            try {
                pincode = Integer.parseInt(strPincode);
            } catch (NumberFormatException ex) {
                System.out.println("error while parsing pincode" + ex);
                message = "Please Enter Only Digits for Pincode";
                RequestDispatcher rd = request.getRequestDispatcher("register.jsp");
                request.setAttribute("message", message);
                rd.forward(request, response);
                return;
            }
            
            if (confPass.equals(password)==false) {
                message = "Password and Confirm Password does not matched";
                RequestDispatcher rd = request.getRequestDispatcher("register.jsp");
                request.setAttribute("message", message);
                rd.forward(request, response);
                return;
            }
            UserPojo user = new UserPojo(email, name, mobile, address, pincode, password);
            UserDaoImpl userDao = new UserDaoImpl();
            message= userDao.register(user);
            RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
            rd.forward(request, response);
        }
    }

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
        processRequest(request, response);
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
        processRequest(request, response);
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
