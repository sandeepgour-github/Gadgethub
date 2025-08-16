/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.servlet;

import in.gadgethub1.dao.implement.ProductDaoImpl;
import in.gadgethub1.pojo.ProductPojo;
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

/**
 *
 * @author DELL
 */
public class AdminStockServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {

            HttpSession session = request.getSession();
            String userName = (String) session.getAttribute("userName");
            String password = (String) session.getAttribute("password");
            String userType = (String) session.getAttribute("userType");
        
            String search = request.getParameter("search");
            String type = request.getParameter("type");
            if (userType == null || !userType.equalsIgnoreCase("admin")) {
                response.sendRedirect("login.jsp?message=Access denied ! Please login as Admin");
            } else if (userName == null || password == null) {
                response.sendRedirect("login.jsp?message=Session Expired ! Please login again");
            }
            ProductDaoImpl productDao = new ProductDaoImpl();
            String message = "All Prducts";
            List<ProductPojo> products = new ArrayList();
            if (search != null) {
                products = productDao.searchAllProducts(search);
                message = "Showing Results for '" + search + "'";

            } else if (type != null) {
                products = productDao.getAllproductsByType(type);
                message = "Showing Results for '" + type + "'";
            } else {
                products = productDao.getAllProducts();
            }
            if (products.isEmpty()) {
                products = productDao.getAllProducts();
                message = "No Items found for '" + ((search != null) ? search : type) + "'";
            }
            RequestDispatcher rd = request.getRequestDispatcher("adminStock.jsp");
            request.setAttribute("userName", userName);
            request.setAttribute("userType", userType);
            request.setAttribute("message", message);
            request.setAttribute("products", products);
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
