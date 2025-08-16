package in.gadgethub1.servlet;

import in.gadgethub1.dao.implement.CartDaoImpl;
import in.gadgethub1.dao.implement.ProductDaoImpl;
import in.gadgethub1.pojo.ProductPojo;
import in.gadgethub1.pojo.CartPojo;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author hp
 */
public class CartDetailsServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        HttpSession session = request.getSession();
        String userName = (String) session.getAttribute("userName");
        String password = (String) session.getAttribute("password");
        String userType = (String) session.getAttribute("userType");
        if (userType == null || !userType.equalsIgnoreCase("customer")) {
            response.sendRedirect("login.jsp?message=Access denied ! Please login as customer");
        }
        String message=request.getParameter("message");
        CartDaoImpl cartDao = new CartDaoImpl();
        //some more code will come here 
        String addStr = request.getParameter("add");
        if (addStr != null) {
            String uid = request.getParameter("uid");
            String pid = request.getParameter("pid");
            int avail = Integer.parseInt(request.getParameter("avail"));
            int cartQty = Integer.parseInt(request.getParameter("qty"));
            if (addStr.equals("1")) {
                cartQty += 1;
            } else {
                cartQty -= 1;
            }
            ProductDaoImpl pr=new ProductDaoImpl();
            ProductPojo p=pr.getProductDetails(pid);
            int stockQty=p.getProQuantity();
            CartPojo cartPojo = new CartPojo();
            cartPojo.setpId(pid);
            cartPojo.setQuantity(cartQty);
            cartPojo.setUserEmail(uid);
            cartDao.updateProductInCart(cartPojo);
        }
        
        ProductDaoImpl productDao = new ProductDaoImpl();
        List<CartPojo> cartItems = cartDao.getAllCartItems(userName);
        Map<String, Object> map = new HashMap<>();
        for (CartPojo cp : cartItems) {
            String prodId = cp.getpId();
            ProductPojo product = productDao.getProductDetails(prodId);
            map.put(prodId, product);
        }
        RequestDispatcher rd = request.getRequestDispatcher("cartDetails.jsp");
        request.setAttribute("userName", userName);
        if(message != null){
        request.setAttribute("message",message);}
        request.setAttribute("cartItems", cartItems);
        request.setAttribute("map", map);
        rd.forward(request, response);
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
     *
     * Tapesh, [31-12-2024 00:00]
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

///*
// * To change this license header, choose License Headers in Project Properties.
// * To change this template file, choose Tools | Templates
// * and open the template in the editor.
// */
//package in.gadgethub1.servlet;
//
//import in.gadgethub1.dao.implement.CartDaoImpl;
//import in.gadgethub1.dao.implement.ProductDaoImpl;
//import in.gadgethub1.pojo.CartPojo;
//import in.gadgethub1.pojo.ProductPojo;
//import in.gadgethub1.pojo.UserPojo;
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
///**
// *
// * @author DELL
// */
//public class CartDetailsServlet extends HttpServlet {
//
//    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        response.setContentType("text/html;charset=UTF-8");
//        try (PrintWriter out = response.getWriter()) {
//
//            HttpSession session = request.getSession();
//            String userName = (String) session.getAttribute("userName");
//            String userType = (String) session.getAttribute("userType");
//            String password = (String) session.getAttribute("password");
//            List<ProductPojo> prodList = (ArrayList<ProductPojo>) request.getAttribute("products");
//            UserPojo user = (UserPojo) request.getAttribute("userData");
//            if (userName == null || password == null || userType == null || userType.equalsIgnoreCase("admin")) {
//                response.sendRedirect("login.jsp?message=please login as customer");
//                return;
//            }
//            //some more code will come here
//            String addStr = request.getParameter("add");
//             System.out.println("addStr="+addStr);
//            if (addStr != null) {
//                System.out.println("chala ..");
//
//                int add = Integer.parseInt("addStr");
//                System.out.println(add);
//                String uId = request.getParameter("uid");
//                String pId = request.getParameter("pid");
//                int availQty = Integer.parseInt(request.getParameter("avail"));
//                int cartQty = Integer.parseInt(request.getParameter("qty"));
//                if (add == 1) {
//                    System.out.println("chala yaha tak..");
//                    cartQty += 1;
//                } else {
//                    cartQty -= 1;
//                }
//                CartDaoImpl cartDao = new CartDaoImpl();
//                CartPojo cart = new CartPojo(uId, pId, cartQty);
//                cartDao.updateProductInCart(cart);
//            }
//            
//            CartDaoImpl cartDao = new CartDaoImpl();
//            ProductDaoImpl productDao = new ProductDaoImpl();
//            List<CartPojo> cartItems = cartDao.getAllCartItems(userName);
//            Map<String, ProductPojo> map = new HashMap<>();
//            for (CartPojo cart : cartItems) {
//                String proId = cart.getpId();
//                ProductPojo product = productDao.getProductDetails(proId);
//                map.put(proId, product);
//            }
////            System.out.println(map);
////            System.out.println(userName);
////            System.out.println(cartItems);
//
//            request.setAttribute("userName", userName);
//            request.setAttribute("cartItems", cartItems);
//            request.setAttribute("map", map);
//       
//            RequestDispatcher rd = request.getRequestDispatcher("cartDetails.jsp");
//            rd.forward(request, response);
//        }
//    }
//
//    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
//    /**
//     * Handles the HTTP <code>GET</code> method.
//     *
//     * @param request servlet request
//     * @param response servlet response
//     * @throws ServletException if a servlet-specific error occurs
//     * @throws IOException if an I/O error occurs
//     */
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        processRequest(request, response);
//    }
//
//    /**
//     * Handles the HTTP <code>POST</code> method.
//     *
//     * @param request servlet request
//     * @param response servlet response
//     * @throws ServletException if a servlet-specific error occurs
//     * @throws IOException if an I/O error occurs
//     */
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        processRequest(request, response);
//    }
//
//    /**
//     * Returns a short description of the servlet.
//     *
//     * @return a String containing servlet description
//     */
//    @Override
//    public String getServletInfo() {
//        return "Short description";
//    }// </editor-fold>
//
//}
