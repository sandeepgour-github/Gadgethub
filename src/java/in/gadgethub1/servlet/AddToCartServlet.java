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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class AddToCartServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {

            HttpSession session = request.getSession();
            String userName = (String) session.getAttribute("userName");
            String userType = (String) session.getAttribute("userType");
            String password = (String) session.getAttribute("password");
            UserPojo user = (UserPojo) request.getAttribute("userData");

            if (userName == null || password == null || userType == null || userType.equalsIgnoreCase("admin")) {
                response.sendRedirect("login.jsp?message=please login as customer");
                return;
            }

            String userId = userName;
            String pid = (String) request.getParameter("pid");
            int pQty = Integer.parseInt((String) request.getParameter("pqty"));
            String action = (String) request.getParameter("action");
            
            Map<String, Integer> map = (HashMap) session.getAttribute("map");
            CartDaoImpl cartDao = new CartDaoImpl();
            ProductDaoImpl productDao = new ProductDaoImpl();
            List<ProductPojo> products = productDao.getAllProducts();
            ProductPojo product = productDao.getProductDetails(pid);//jo pid userHome.jsp se aa rhi hai us id ka product nikila
            int avlQty = product.getProQuantity();//fir uski db se qty nikali
            int cartQty = cartDao.getCartItemCount(userId, pid);//us product ki cart me pahle se kitni qty hai vo nikali
        
            pQty += cartQty;//fir userHome se aayi gty me jod diya
         
            if (action != null) {
                //logic for buy now
                
                CartPojo cart = new CartPojo(userId, pid, pQty);
                cartDao.updateProductInCart(cart);
                RequestDispatcher rd = request.getRequestDispatcher("./CartDetailsServlet");
                rd.forward(request, response);
            } else if (pQty == cartQty) {
                //logic for remove
                cartDao.removeAProduct(userId, pid);
                String status="Product Remove Successfully";
                map.put(pid, pQty);
                request.setAttribute("userData", user);
                request.setAttribute("userName", userName);
                request.setAttribute("userType", userType);
                request.setAttribute("message", status);
                request.setAttribute("products", products);
                request.setAttribute("map", map);
                RequestDispatcher rd = request.getRequestDispatcher("./UserHomeServlet");
                rd.forward(request, response);
            } else if (pQty > avlQty) {
                //demand
                String status = null;
                if (avlQty == 0) {
                    status = "Product Out of Stock!";

                } else {
                    CartPojo cart = new CartPojo(userId, pid, avlQty);
                    cartDao.updateProductInCart(cart);
                    status = "Only " + avlQty + " no of " + product.getProName() + " are available, so we are adding only " + avlQty + " products in your cart";
                    DemandDaoImpl demandDao = new DemandDaoImpl();
                    DemandPojo demand = new DemandPojo(userId, pid, pQty - avlQty);
                    boolean flag = demandDao.addProduct(demand);
                    if (flag) {
                        status += "<br/>Later we will mail you when " + (pQty-avlQty) + " no of Items will be available";
                    }
                    RequestDispatcher rd = request.getRequestDispatcher("./CartDetailsServlet");
                    request.setAttribute("message", status);
                    rd.forward(request, response);
                }
            } else {
                //Add To Cart
//                CartPojo cart=new CartPojo(userId,pid,pQty);
//                String status=cartDao.addProductToCart(cart);
//                System.out.println(status);
//                   
//                    System.out.println(map);
//                    session.setAttribute("userName",userName);
//                    session.setAttribute("userData",user);
//                    session.setAttribute("userType",userType);
//                    session.setAttribute("password", password);
//                RequestDispatcher rd=request.getRequestDispatcher("./UserHomeServlet");
//                rd.forward(request, response);

                String status = cartDao.updateProductInCart(new CartPojo(userId, pid, pQty));
                map.put(pid, pQty);
                RequestDispatcher rd = request.getRequestDispatcher("./UserHomeServlet");
//             out.println("<script>document.getElementById('message').innerHTML='"+status+"'</script>");
//             rd.include(request, response);
                request.setAttribute("userData", user);
                request.setAttribute("userName", userName);
                request.setAttribute("userType", userType);
                request.setAttribute("message", status);
                request.setAttribute("products", products);
                request.setAttribute("map", map);
                rd.forward(request, response);
            }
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
