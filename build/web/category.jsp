<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="in.gadgethub1.dao.implement.ProductDaoImpl,java.util.*"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
        <title>Categories of the Products</title>
    </head>
    <body>
        <%
            String userType = (String) request.getAttribute("userType");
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
            <li class="nav-item dropdown" style="position: relative">
                <a
                    class="nav-link dropdown-toggle"
                    href="#"
                    id="dropdownMenuLink"
                    role="button"
                    data-bs-toggle="dropdown"
                    aria-expanded="false"
                    >
                    Category
                </a>
                <ul class="dropdown-menu" aria-labelledby="dropdownMenuLink">
                    <%
                        ProductDaoImpl productDao = new ProductDaoImpl();
                        List<String> productTypes = productDao.getAllProductsType();
                        for (String type : productTypes) {
                            String str = type.substring(0, 1).toUpperCase() + type.substring(1).toLowerCase();
                    %>
                    <li>
                       <!-- <a href="LandingServlet?type=<%=type%>" class="dropdown-item"><%=str%></a>-->
                        <input type="submit" class="dropdown-item" value=<%=str%> name="type" />
                    </li>
                    <%
                        }
                    %>
                </ul>
            </li>
        </form>

    </body>
</html>
