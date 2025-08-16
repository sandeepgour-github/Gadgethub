/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.servlet;

import in.gadgethub1.dao.implement.OrderDaoImpl;
import in.gadgethub1.pojo.OrderDetailsPojo;
import java.io.IOException;
import java.io.PrintWriter;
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
public class OrderServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {

            HttpSession session = request.getSession();
            String userName = (String) session.getAttribute("userName");
            String password = (String) session.getAttribute("password");
            if (userName == null || password == null) {
                response.sendRedirect("login.jsp?message=Access denied ! please login as customer");
                return;
            }

               String sAmount = request.getParameter("amount");
      
                OrderDaoImpl orderDao = new OrderDaoImpl();
                if(sAmount != null){
                double amount = Double.parseDouble(sAmount);
                String status = orderDao.paymentSuccess(userName, amount);
                request.setAttribute("status", status);
                }
                List<OrderDetailsPojo> orders = orderDao.getAllOrderDetails(userName);
                request.setAttribute("orders", orders);
                RequestDispatcher rd = request.getRequestDispatcher("orderDetails.jsp");
                rd.forward(request, response);
            }
        }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
}
