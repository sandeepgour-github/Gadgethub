/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.servlet;

import in.gadgethub1.dao.implement.ProductDaoImpl;
import in.gadgethub1.pojo.ProductPojo;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

@MultipartConfig(maxFileSize=161777215)//Used for accepting files as uploaded from jsp or html
public class AddProductServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
          HttpSession session =request.getSession();
          String userName=(String)session.getAttribute("userName");
          String password=(String)session.getAttribute("password");
          String userType=(String)session.getAttribute("userType");
          
          String search=request.getParameter("search");
          String type = request.getParameter("type");
          if(userType==null || !userType.equalsIgnoreCase("admin")){
              response.sendRedirect("login.jsp?message=Access denied ! Please login as Admin");
          }else if(userName==null || password==null){
              response.sendRedirect("login.jsp?message=Session Expired ! Please login agian");
          }
          
          String status="Product Registration Failed";
          String proName=request.getParameter("name");
          String proType=request.getParameter("type");
          String proInfo=request.getParameter("info");
          RequestDispatcher rd=null;
          double proPrice=0.0;
          int proQuantity=0;
          String priceParam=request.getParameter("price");
          if(priceParam != null){
              try{
                  proPrice=Double.parseDouble(priceParam);
              }catch(NumberFormatException ex){
                  status="please enter  price in correct format ";
                  request.setAttribute("message",status);
                  rd=request.getRequestDispatcher("./addProduct.jsp");
                  rd.forward(request,response);
                  return;
          }
        }else{
              status="please enter price";
              request.setAttribute("message",status);
              rd=request.getRequestDispatcher("./addProduct.jsp");
              rd.forward(request,response);
              return;
          }
          
           String qtyParam=request.getParameter("quantity");
           if(qtyParam != null){
              try{
                  proQuantity=Integer.parseInt(qtyParam);
              }catch(NumberFormatException ex){
                  status="please enter  correct quantity";
                  request.setAttribute("message",status);
                  rd=request.getRequestDispatcher("./addProduct.jsp");
                  rd.forward(request,response);
                  return;
          }
        }else{
              status="please enter quantiy";
              request.setAttribute("message",status);
              rd=request.getRequestDispatcher("./addProduct.jsp");
              rd.forward(request,response);
              return;
          }
        //Fetching the file
        
        Part part=request.getPart("image");
        InputStream img = part.getInputStream();
        ProductPojo product=new ProductPojo(null,proName,proType,proInfo,proPrice,proQuantity,img);
        
        //Send the product to DB
        ProductDaoImpl productDao=new ProductDaoImpl();
        status=productDao.addProduct(product);
        request.setAttribute("message", status);
        rd=request.getRequestDispatcher("./addProduct.jsp");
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
