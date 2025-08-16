/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.servlet;

import in.gadgethub1.dao.implement.CartDaoImpl;
import in.gadgethub1.dao.implement.DemandDaoImpl;
import in.gadgethub1.dao.implement.ProductDaoImpl;
import in.gadgethub1.pojo.CartPojo;
import in.gadgethub1.pojo.DemandPojo;
import in.gadgethub1.pojo.ProductPojo;
import in.gadgethub1.pojo.UserPojo;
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
public class UpdateCartServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {

            HttpSession session = request.getSession();
            String userName = (String) session.getAttribute("userName");
            String userType = (String) session.getAttribute("userType");
            String password = (String) session.getAttribute("password");
            List<ProductPojo> prodList = (ArrayList<ProductPojo>) request.getAttribute("products");
            UserPojo user = (UserPojo) request.getAttribute("userData");
            if (userName == null || password == null || userType == null || userType.equalsIgnoreCase("admin")) {
                response.sendRedirect("login.jsp?message=please login as customer");
                return;
            }
            String proId = request.getParameter("pid");
            int pQty = Integer.parseInt(request.getParameter("pqty"));
            ProductDaoImpl productDao = new ProductDaoImpl();
            CartDaoImpl cartDao = new CartDaoImpl();
            ProductPojo product = productDao.getProductDetails(proId);
            int availQty = productDao.getProductQuantity(proId);
            String status=null;
            if(pQty==0){
               cartDao.removeAProduct(userName, proId);
               status="Product Removed Successfully";
            }
            else if (availQty < pQty) {
                status = "Only " + availQty + " no of " + product.getProName() + " are available in the stock! So we ca add only " + availQty + " products in your cart";
                DemandDaoImpl demandDao = new DemandDaoImpl();
                DemandPojo demand = new DemandPojo(userName, proId, pQty - availQty);
                boolean flag = demandDao.addProduct(demand);
                if (flag == true) {
                    status += "<br/>Later we will mail you when " + product.getProName() + " will be available";
                }
            } else {
                 status = cartDao.updateProductInCart(new CartPojo(userName, proId, pQty));
            }
            RequestDispatcher rd = request.getRequestDispatcher("./CartDetailsServlet");
            request.setAttribute("message", status);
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
