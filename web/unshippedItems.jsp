<%@page import="in.gadgethub1.pojo.UserPojo"%>
<%@page import="in.gadgethub1.dao.implement.UserDaoImpl"%>
<%@page import="in.gadgethub1.dao.implement.TransactionDaoImpl"%>
<%@page import="in.gadgethub1.pojo.OrderPojo"%>
<%@page import="java.util.List"%>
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
        <%
            List<OrderPojo> orders = (List<OrderPojo>) request.getAttribute("orders");
            boolean flag=false;
            TransactionDaoImpl transDao=new TransactionDaoImpl();
            UserDaoImpl userDao=new UserDaoImpl();
        %> 
        <div class="text-primary text-center h3 mt-3 mb-3">UnShipped Orders</div>
        <div class="container-fluid mt-5 mb-5">
            <div class="table-responsive">
                <table class="table table-hover">
                    <thead>
                        <tr>
                            <th>Transaction Id</th>
                            <th>Product Id</th>
                            <th>User email id</th>
                            <th>Address</th>
                            <th>Qty</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            if (!orders.isEmpty()) {
                                for (OrderPojo order : orders) {
                                    if (order.getShipped() == 0) { 
                                        flag=true;
                                        String userId=transDao.getUserId(order.getOrderid());
                                        UserPojo user=userDao.getUserDetails(userId);
                        %>
                        <tr>
                            <td><%=order.getOrderid()%></td>
                            <td><a href="UpdateProductByIdServlet?prodid=<%=order.getProid()%>"><%=order.getProid()%></a></td>
                            <td><%=userId%></td>
                            <td><%=user.getAddress()%></td>
                            <td><%=order.getQuantity()%></td>
                            <td class="text-primary">READY_TO_SHIP</td>
                            <td><a href="./UnshippedItemsServlet?orderId=<%=order.getOrderid()%>&proId=<%=order.getProid()%>" class="btn btn-warning">Ship Now</a></td>
                        </tr>
                        <%
                                }
                            }
                        }
                        if(orders.isEmpty() || flag==false){
                        %>
                        <tr class="text-center">
                            <td colspan="7">No items available</td>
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
