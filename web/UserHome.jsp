<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
         pageEncoding="ISO-8859-1"%>
<%@ page import="in.gadgethub1.utility.*,java.util.*"%>
<%@ page import="in.gadgethub1.pojo.ProductPojo"%>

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
        <link rel="stylesheet" href="style.css" />
        <link
            rel="stylesheet"
            href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css"
            />
    </head>
    <body style="background-color: #e6ffcc">
        
        <jsp:include page="header.jsp" />
        
        <div class="bg-warning" style="height: 16px"></div>
        <div id="message" class="text-center m-3 text-primary h3"><%=request.getAttribute("message")%></div>
        <!-- Start of Product Items List -->
        <div class="container">
            <div class="row text-center">
                <%  
                    Map<String, Integer> mapList = (HashMap) session.getAttribute("map");
                    String userName = (String) request.getAttribute("userName");
                    List<ProductPojo> prodList = (ArrayList<ProductPojo>) request.getAttribute("products");
                    UserPojo user=(UserPojo)request.getAttribute("userData");
                    String userType=(String)request.getAttribute("userType");
                    for (ProductPojo product : prodList) {
                        int cartQty = mapList.get(product.getProId());
                %>
                <div class="col-sm-4">
                    <div class="thumbnail mt-3 mb-3">
                        <a href="showProductDetailsServlet?uid=<%=userName%>&proid=<%=product.getProId()%>&qty=<%=cartQty%>">
                            <img
                                src="ShowImageServlet?pid=<%=product.getProId()%>"
                                alt="Product"
                                title="<%=product.getProType()%>"
                                style="height: 150px; max-width: 180px"
                                class="mt-3"
                                />
                        </a>
                        
                        <p class="productname"><%=cartQty%></p>
                        <p class="productname"><%=product.getProName()%></p>
                        <%
                            String disc = product.getProInfo();
                            disc = disc.substring(0, Math.min(100, disc.length()));
                        %>
                        <p class="productinfo"><%=disc%></p>
                        <p class="price">Rs <%=product.getProPrice()%></p>
                        <form method="post">
                            <%if (cartQty == 0) {%>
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
                                formaction="./AddToCartServlet?uid=<%=userName%>&pid=<%=product.getProId()%>&pqty=1&action=buy"
                  
                                class="btn btn-primary"
                                >
                                Buy Now
                            </button>
                            <% } else {%>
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
                                formaction="./CartDetailsServlet"
                                class="btn btn-success"
                                >
                                Checkout
                            </button>
                            <% }%>
                        </form>
                        <br />
                    </div>
                </div>
                <% }%>
            </div>
        </div>
        <!-- End of Product Items List -->

        <%@ include file="footer.jsp"%>
    </body>
</html>
