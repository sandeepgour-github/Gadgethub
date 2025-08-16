<%-- 
    Document   : category2
    Created on : 27 Nov, 2024, 8:50:01 PM
    Author     : DELL
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello World!</h1>
    </body>
</html>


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
                String userType=(String)request.getAttribute("userType");
                if(userType.equalsIgnoreCase("admin")){       
             %>
            <form class="form-inline" action="./AdminViewServlet" method="get">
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
                                    ProductDaoImpl productDao=new ProductDaoImpl();
                                    List<String> productTypes=productDao.getAllProductsType();
                                    for(String type:productTypes){
                                        String str=type.substring(0,1).toUpperCase()+type.substring(1).toLowerCase();
                                %>
                                <li>
                                   <a href="AdminViewServlet?type=<%=type%>" class="dropdown-item"><%=str%></a>                              
                                </li>
                                <%
                                    }
                                %>
			</ul>
		</li>
            </form>
	    <%
               }else{    
            %>	
            <form class="form-inline" action="./LandingServlet" method="get">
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
                                    ProductDaoImpl productDao=new ProductDaoImpl();
                                    List<String> productTypes=productDao.getAllProductsType();
                                    for(String type:productTypes){
                                        String str=type.substring(0,1).toUpperCase()+type.substring(1).toLowerCase();
                                %>
                                <li>
                                   <a href="./LandingServlet?type=<%=type%>" class="dropdown-item"><%=str%></a>                              
                                </li>
                                <%
                                    }
                                %>
			</ul>
		</li>
            </form>
            <%
               }   
            %>	
	</body>
</html>
