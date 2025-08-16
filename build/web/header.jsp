<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
         pageEncoding="ISO-8859-1"%>
<%@page import="in.gadgethub1.pojo.*,in.gadgethub1.dao.implement.*,in.gadgethub1.dao.*,in.gadgethub1.utility.*"%>
<%@ page import="in.gadgethub1.dao.implement.CartDaoImpl"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Logout Header</title>
        <meta charset="utf-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1" />

        <link
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
            rel="stylesheet"
            />

        <link rel="stylesheet" href="mycss.css" />

        <link
            rel="stylesheet"
            href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css"
            />
    </head>
    <body style="background-color: #e6ffcc">
        <% /* Checking the user credentials for guest user */
            String userType = (String) session.getAttribute("userType");
            String userName = (String) session.getAttribute("userName");
            UserDaoImpl user = new UserDaoImpl();
            String firstName = user.getFirstName(userName);
            if (userType == null) {
                //guest
%>

        <!-- Starting Navigation Bar -->
        <nav class="navbar navbar-expand-lg navbar-custom">
            <div class="container-fluid">
                <a class="navbar-brand" href="LandingServlet">
                    <%=AppInfo.appName%>
                </a>
                <button
                    class="navbar-toggler"
                    type="button"
                    data-bs-toggle="collapse"
                    data-bs-target="#navbarNav"
                    aria-controls="navbarNav"
                    aria-expanded="false"
                    aria-label="Toggle navigation"
                    >
                    <span class="navbar-toggler-icon"></span>
                </button>
                <div class="collapse navbar-collapse" id="navbarNav">
                    <ul class="navbar-nav ms-auto">
                        <!--Category JSP file-->
                        <jsp:include page="category.jsp" />
                        <li class="nav-item">
                            <a class="nav-link" href="LandingServlet">Products</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="login.jsp">Login</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="register.jsp">Register</a>
                        </li>

                    </ul>
                </div>
            </div>
        </nav>

        <%
        } /* CUSTOMER HEADER */ else if (userType.equalsIgnoreCase("Customer")) {

            CartDaoImpl cartDao = new CartDaoImpl();
            int notf = cartDao.getAllCartItems(userName).size();
        %> 
        <!--customer navbar starts here-->
        <nav class="navbar navbar-expand-lg navbar-custom"> 
            <div class="container-fluid"> 
                <a class="navbar-brand" href="./UserHomeServlet"> 
                    <%=AppInfo.appName%> 
                </a> 
                <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" 
                        aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation"> 
                    <span class="navbar-toggler-icon"></span> 
                </button> 
                <div class="collapse navbar-collapse" id="navbarNav"> 
                    <ul class="navbar-nav ms-auto"> 
                        <!--Category JSP file--> 
                        <jsp:include page="category.jsp" /> 
                        <li class="nav-item"> 
                            <a href="./UserHomeServlet" class="nav-link">Products</a> 
                        </li> 
                        <%
                            if (notf == 0) {
                        %> 
                        <li class="nav-item"><a class="nav-link" href="./CartDetailsServlet"><span 
                                    class="glyphiconglyphicon-shopping-cart"></span>Cart 
                            </a></li> 

                        <%
                        } else {
                        %> 
                        <li class="nav-item"><a class="nav-link" href="./CartDetailsServlet" 
                                                style="margin: 0px; padding: 0px;" id="mycart"><i 
                                    data-count="<%=notf%>" 
                                    class="fa fa-shopping-cart fa-3x icon-white badge" 
                                    style="background-color: #333; margin: 0px; padding: 0px; padding-bottom: 0px; padding-top: 5px;"> 
                                </i></a></li> 
                                <%
                                    }
                                %> 
                        <li class="nav-item"><a class="nav-link" href="./OrderServlet">Orders</a></li> 
                        <li class="nav-item"><a class="nav-link" href="./UserProfileServlet">Profile</a></li> 
                        <li class="nav-item"><a class="nav-link" href="./LogoutServlet">Logout</a></li> 
                    </ul> 
                </div> 
            </div> 
        </nav> 
        <!--customer navbar ends here-->

        <%
        } /* ADMIN HEADER */ else {
            OrderDaoImpl orderDao = new OrderDaoImpl();
            int orders = orderDao.orderCount();
        %> 
        <nav class="navbar navbar-expand-lg navbar-custom"> 
            <div class="container-fluid"> 
                <a class="navbar-brand" href="./AdminViewServlet"> 
                    <%=AppInfo.appName%> 
                </a> 
                <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" 
                        aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation"> 
                    <span class="navbar-toggler-icon"></span> 
                </button> 
                <div class="collapse navbar-collapse" id="navbarNav"> 
                    <ul class="navbar-nav ms-auto"> 
                        <li class="nav-item"> 
                            <a class="nav-link" href="./AdminViewServlet">Products</a> 
                        </li> 
                        <li class="nav-item dropdown"> 

                            <jsp:include page="category.jsp" /> 
                        </li> 
                        <li class="nav-item"><a class="nav-link" href="./AdminStockServlet">Stock</a></li> 
                        <li class="nav-item"><a class="nav-link" href="./ShippedItemServlet">Shipped</a></li> 
                        <!--                        <li class="nav-item"><a class="nav-link" href="./UnshippedItemsServlet" style="margin: 0px; padding: 0px;" id="mycart"><i 
                                                           
                                                            style="background-color: #333; margin: 0px; padding: 0px; padding-bottom: 0px; padding-top: 5px;"> <%=orders%>
                                                        </i>orders</a></li> -->
                        <li class="nav-item">
                            <a class="nav-link position-relative" href="./UnshippedItemsServlet" id="mycart">
                                Orders
                                <span style="background-color:orangered; align-items: center;border-radius:50%;padding:5px;margin:5px;">
                                    <%= orders%>
                                </span>
                            </a>
                        </li>

                        <li class="nav-item dropdown">
                            <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-bs-toggle="dropdown" 
                               aria-expanded="false"> 
                                Update Item 
                            </a> 
                            <ul class="dropdown-menu" aria-labelledby="navbarDropdown"> 
                                <li><a href="addProduct.jsp" class="dropdown-item">Add Product</a></li> 
                                <li><a href="removeProduct.jsp" class="dropdown-item">Remove Product</a></li> 
                                <li><a href="updateProductById.jsp" class="dropdown-item">Update Product</a></li> 
                            </ul> 
                        </li> 
                        <li class="nav-item"> 
                            <a class="nav-link" href="./LogoutServlet">Logout</a> 
                        </li> 
                    </ul> 
                </div> 
            </div> 
        </nav> 
        <%}
        %>     
        <!-- End of Navigation Bar --> 

        <!--Company Header Starting  -->
        <div
            class="container-fluid text-center bg-warning mt-0 p-3"
            style="--bs-bg-opacity: 0.5"
            >
            <h2><%=AppInfo.appName%></h2>
            <h6>We specialize in Electronics</h6>

            <%
                String actionValue = "";
                if (userType == null) {
                    actionValue = "./LandingServlet";
                } else if (userType.equalsIgnoreCase("customer")) {
                    actionValue = "./UserHomeServlet";
                } else {
                    actionValue = "./AdminViewServlet";
                }
            %>
            <form class="form-inline" action="<%=actionValue%>" method="get">
                <div class="input-group">
                    <input
                        type="text"
                        class="form-control"
                        name="search"
                        placeholder="Search Items"
                        required
                        />

                    <input type="submit" class="btn btn-primary" value="Search" />
                </div>
            </form>
            <p
                align="center"
                style="
                color: blue;
                font-weight: bold;
                margin-top: 5px;
                margin-bottom: 5px;
                "
                id="message"
                >
                Hello <% if (userName != null) {
                        String firstL = firstName.substring(0, 1).toUpperCase();
                        String remainL = firstName.substring(1).toLowerCase();
                %>
                <%=firstL + remainL + " !"%>
                <%
                    }
                %>

            </p>
        </div>
        <!-- Company Header Ending -->
        <script src="alert.js"></script>
    </body>
</html>

