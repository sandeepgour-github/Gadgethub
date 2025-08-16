<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%>

<%@ page import="in.gadgethub1.utility.*,java.util.*"%>
<%@ page import="in.gadgethub1.pojo.ProductPojo"%>

<%@ page import="in.gadgethub1.dao.implement.ProductDaoImpl"%>

<%@ page import="in.gadgethub1.dao.implement.*,in.gadgethub1.dao.*"%>
<%@ page import="in.gadgethub1.pojo.*,javax.servlet.ServletOutputStream"%>
<!DOCTYPE html>
<html>
	<head>
		<title><%=AppInfo.appName%> Application</title>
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
	<body style="background-color: #e6f9e6 ">
		<jsp:include page="header.jsp" />

		<div class="text-center m-3 text-primary h3"><%=request.getAttribute("message")%></div>
                
		<!-- Start of Product Details here -->
                <div class=" py-4">
                    <div class="container">
			<div class="row justify-content-center">
				<% 
                                     ProductPojo product=(ProductPojo)request.getAttribute("product");
                                     int cartQty=(int)request.getAttribute("qty");
                                     String userName=(String)request.getAttribute("uid");
                                %>
                                <div class="col-md-6 col-lg-4" style="text-align: center">
					<div class="card mt-3 mb-3" style="display:flex;align-items: center;justify-content: center">  
                                                <img
							src="ShowImageServlet?pid=<%=product.getProId()%>"
							alt="Product"
                                                        title="<%=product.getProType()%>"
							style="height: 150px; max-width: 180px;cursor:pointer "
							class="m-2"
						/>
                                                <p class="productname"><%=product.getProName()%></p>
						<% /* JAva Code */ %>
						<p class="productinfo"><%=product.getProInfo()%></p>
						<p class="price">Rs <%=product.getProPrice()%></p>                                             
						<form method="post">
							<% if(cartQty==0){%>
							<button
								type="submit"
								formaction="./AddToCartServlet?uid=<%=userName%>&pid=<%=product.getProId()%>&pqty=1"
								class="btn btn-warning"
							>
								Add to Cart
							</button>
							&nbsp;&nbsp;&nbsp;
							<button
								type="submit"
								formaction="./AddToCartServlet?uid=<%=userName%>&pid=<%=product.getProId()%>&pqty=1"
								class="btn btn-primary"
							>
								Buy Now
							</button>
							<% } else { %>
							<button
								type="submit"
								formaction="./AddToCartServlet?uid=<%=userName%>&pid=<%=product.getProId()%>&pqty=0"
								class="btn btn-danger"
							>
								Remove From Cart
							</button>
							&nbsp;&nbsp;&nbsp;
							<button
								type="submit"
								formaction="cartDetails.jsp"
								class="btn btn-success"
							>
								Checkout
							</button>
                                                        <% } %>
						</form>
						<br />
					</div>
				</div>
			</div>
		</div>
            </div>
		<!-- End of Product Details here -->

		<%@ include file="footer.jsp"%>
	</body>
</html>
