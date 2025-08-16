
<%@page import="in.gadgethub1.dao.implement.OrderDaoImpl"%>
<%@page import="in.gadgethub1.dao.OrderDao"%>
<%@page import="in.gadgethub1.pojo.ProductPojo"%>
<%@page import="java.util.*"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1" />
        <title>Bootstrap demo</title>
        <link
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
            rel="stylesheet"
            integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH"
            crossorigin="anonymous"
            />
    </head>
    <body>
        <jsp:include page="header.jsp"/>

        <div class="text-primary text-center h3 mt-3 mb-3">Product Stock</div>
        <div class="container-fluid">
            <div class="table-responsive">
                <table class="table table-hover">
                    <thead>
                        <tr>
                            <th>Product Image</th>
                            <th>Product ID</th>
                            <th>Product Name</th>
                            <th>Product Type</th>
                            <th>Price</th>
                            <th>Sold Qty</th>
                            <th>Stock Qty</th>
                            <th colspan="2" class="text-center">Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            String userName = (String) request.getAttribute("userName");
                            String userType = (String) request.getAttribute("userType");
                            String message = (String) request.getAttribute("message");
                            List<ProductPojo> products = (ArrayList<ProductPojo>) request.getAttribute("products");
                            OrderDao orderDao=new OrderDaoImpl();
                            for (ProductPojo product : products) {
                        %>
                        <tr>
                            <td>
                                <img src="./ShowImageServlet?pid=<%=product.getProId()%>" alt="" width="100px" height="100px" />
                            </td>
                            <td><a href="UpdateProductByIdServlet?prodid=<%=product.getProId()%>"><%=product.getProId()%></a></td>
                            <td><%=product.getProName()%></td>
                            <td><%=product.getProType().toUpperCase()%></td>
                            <td><%=product.getProPrice()%></td>
                            <td><%=orderDao.getSoldQty(product.getProId())%></td>
                            <td><%=product.getProQuantity()%></td>
                            <td>
                                <a href="./UpdateProductByIdServlet?prodid=<%=product.getProId()%>">
                                    <button type="submit" class="btn btn-primary">Update</button>
                                </a>
                            </td>
                            <td>
                                <a href="./RemoveProductServlet?prodid=<%=product.getProId()%>&from=adminStock">
                                    <button type="submit" class="btn btn-danger">Remove</button>
                                </a>
                            </td>
                        </tr>
                        <%
                            }
                           if(products.isEmpty()){
                        %>
                        <tr>
                            <td colspan="8" class="text-center">No items available</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>
        </div>
        <jsp:include page="footer.jsp"/>
       
    </body>
</html>
