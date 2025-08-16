<%@page import="in.gadgethub1.pojo.CartPojo"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.HashMap"%>
<%@page import="in.gadgethub1.pojo.ProductPojo"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" 
         pageEncoding="ISO-8859-1"%> 

<!DOCTYPE html> 
<html> 
    <head> 
        <title>Cart Details</title> 
        <meta charset="utf-8"> 
        <meta name="viewport" content="width=device-width, initial-scale=1"> 
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous"> 

        <link rel="stylesheet" href="mycss.css"> 
        <link rel="stylesheet" href="style.css" />
    </head> 
    <body style="background-color: #E6F9E6;"> 


        <jsp:include page="header.jsp" /> 

        <div class="text-center h3 m-3 text-primary">Cart Items</div> 
        <%
            String message = (String) request.getAttribute("message");
            if (message != null) {%>
        <div  class="text-center h4 m-2 text-danger"><%=message%></div>
        <%}%>
        <div class="container"> 

            <table class="table table-hover"> 
                <thead> 
                    <tr> 
                        <th>Picture</th> 
                        <th>Products</th> 
                        <th>Price</th> 
                        <th>Quantity</th> 
                        <th>Add</th> 
                        <th>Remove</th> 
                        <th>Amount</th> 
                    </tr> 
                </thead> 
                <tbody> 
                    <%
                        String userName = (String) request.getAttribute("userName");
                        List<CartPojo> cartItems = (ArrayList) request.getAttribute("cartItems");
                        Map<String, ProductPojo> map = (HashMap) request.getAttribute("map");

                        double totalAmount = 0.0;
                        for (CartPojo item : cartItems) {
                            String proId = item.getpId();
                            int proQty = item.getQuantity();
                            ProductPojo product = map.get(proId);
                            double proPrice = product.getProPrice();
                            double currAmount = proQty * proPrice;
                            totalAmount += currAmount;
                            if (proQty > 0) {
                    %> 

                    <tr> 
                        <td><img src="./ShowImageServlet?pid=<%=product.getProId()%>" 
                                 style="width: 50px; height: 50px;"></td> 
                        <td><%=product.getProName()%></td> 

                        <td><%=product.getProPrice()%></td> 
                        <td><form method="post" action="./UpdateCartServlet"> 
                                <input type="number" name="pqty" value="<%=proQty%>" 
                                       style="max-width: 70px;" min="0"><input type="hidden" 
                                       name="pid" value="<%=product.getProId()%>"><input 
                                       type="submit" name="Update" value="Update" 
                                       style="max-width: 80px;"> 
                            </form></td> 
                        <td><a 
                                href="CartDetailsServlet?add=1&uid=<%=userName%>&pid=<%=product.getProId()%>&avail=<%=product.getProQuantity()%>&qty=<%=proQty%>"><i 
                                    class="fa fa-plus"></i></a></td> 
                        <td><a 
                                href="CartDetailsServlet?add=0&uid=<%=userName%>&pid=<%=product.getProId()%>&avail=<%=product.getProQuantity()%>&qty=<%=proQty%>"><i 
                                    class="fa fa-minus"></i></a></td> 
                        <td><%=currAmount%></td> 
                    </tr> 

                    <%
                            }
                        }%> 

                    <tr style="background-color: grey; color: white;"> 
                        <td colspan="6" style="text-align: center;">Total Amount to 
                            Pay (in Rupees)</td> 
                        <td><%=totalAmount%></td> 
                    </tr> 
                    <%
                        if (totalAmount != 0) {
                    %> 
                    <tr style="background-color: grey; color: white;"> 
                        <td colspan="2" style="text-align: center;"> 
                        <td><form method="post"> 
                                <button formaction="./UserHomeServlet" 
                                        style="background-color: black; color: white;">Cancel</button> 
                            </form></td> 
                        <td colspan="2" align="center"><form method="post"> 
                                <button style="background-color: blue; color: white;" 
                                        formaction="payment.jsp?amount=<%=totalAmount%>">Pay Now</button> 
                            </form></td> 
                         <td colspan="2" align="center"><form method="post"> 
                                <button style="background-color: crimson; color: white;" 
                                        formaction="./RemoveAllProductServlet?userId=<%=userName%>">Remove All</button> 
                            </form></td> 
                    </tr> 
                    <%
                        }
                    %> 
                </tbody> 
            </table> 
        </div> 
        <!-- End of Product Items List --> 


        <%@ include file="footer.jsp"%> 

    </body> 
</html>