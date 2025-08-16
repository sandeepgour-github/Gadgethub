package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import in.gadgethub1.utility.*;
import java.util.*;
import in.gadgethub1.pojo.ProductPojo;
import in.gadgethub1.pojo.ProductPojo;
import in.gadgethub1.dao.implement.ProductDaoImpl;
import in.gadgethub1.dao.implement.*;
import in.gadgethub1.dao.*;
import in.gadgethub1.pojo.*;
import javax.servlet.ServletOutputStream;

public final class index_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  static {
    _jspx_dependants = new java.util.ArrayList<String>(1);
    _jspx_dependants.add("/footer.jsp");
  }

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html; charset=ISO-8859-1");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>");
      out.print(AppInfo.appName);
      out.write(" Application</title>\n");
      out.write("        <meta charset=\"utf-8\" />\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\" />\n");
      out.write("        <link\n");
      out.write("            href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css\"\n");
      out.write("            rel=\"stylesheet\"\n");
      out.write("            />\n");
      out.write("        <link rel=\"stylesheet\" href=\"mycss.css\" />\n");
      out.write("        <link\n");
      out.write("            rel=\"stylesheet\"\n");
      out.write("            href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css\"\n");
      out.write("            />\n");
      out.write("    </head>\n");
      out.write("    <body style=\"background-color: #e6f9e6\">\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "header.jsp", out, false);
      out.write("\n");
      out.write("\n");
      out.write("        <div class=\"text-center m-3 text-primary h3\">");
      out.print(request.getAttribute("message"));
      out.write("</div>\n");
      out.write("        <!-- Start of Product Items List -->\n");
      out.write("        <div class=\"container\">\n");
      out.write("            <div class=\"row text-center\">\n");
      out.write("                ");
 Map<String, Integer> mapList = (HashMap) request.getAttribute("map");
                    String userName = (String) request.getAttribute("userName");
                    List<ProductPojo> prodList = (ArrayList<ProductPojo>) request.getAttribute("products");
                    String productId = "P20230423084152";
                    for (ProductPojo product : prodList) {
                        int cartQty = mapList.get(product.getProId());
                
      out.write("\n");
      out.write("                <div class=\"col-sm-4\">\n");
      out.write("                    <div class=\"thumbnail mt-3 mb-3\">\n");
      out.write("                        <a href=\"showProductDetailsServlet?proid=");
      out.print(productId);
      out.write("\">\n");
      out.write("                            <img\n");
      out.write("                                src=\"ShowImageServlet?pid=");
      out.print(product.getProId());
      out.write("\"\n");
      out.write("                                alt=\"Product\"\n");
      out.write("                                title=\"image\"\n");
      out.write("                                style=\"height: 150px; max-width: 180px\"\n");
      out.write("                                class=\"mt-3\"\n");
      out.write("                                /></a>\n");
      out.write("\n");
      out.write("                        <p class=\"productname\">");
      out.print(cartQty);
      out.write("</p>\n");
      out.write("                        <p class=\"productname\">");
      out.print(product.getProId());
      out.write("</p>\n");
      out.write("\n");
      out.write("                        <p class=\"productname\">");
      out.print(product.getProName());
      out.write("</p>\n");
      out.write("                        ");

                            String disc = product.getProInfo();
                            disc = disc.substring(0, Math.min(100, disc.length()));
                        
      out.write("\n");
      out.write("                        <p class=\"productinfo\">");
      out.print(disc);
      out.write("</p>\n");
      out.write("                        <p class=\"price\">Rs ");
      out.print(product.getProPrice());
      out.write("</p>\n");
      out.write("                        <form method=\"post\">\n");
      out.write("                            ");
if (cartQty == 0) {
      out.write("\n");
      out.write("                            <button\n");
      out.write("                                type=\"submit\"\n");
      out.write("                                formaction=\"./AddToCartServlet?uid=");
      out.print(userName);
      out.write("&pid=");
      out.print(product.getProId());
      out.write("&pqty=1\"\n");
      out.write("                                class=\"btn btn-warning\"\n");
      out.write("                                >\n");
      out.write("                                Add to Cart\n");
      out.write("                            </button>\n");
      out.write("                            &nbsp;&nbsp;&nbsp;\n");
      out.write("                            <button\n");
      out.write("                                type=\"submit\"\n");
      out.write("                                formaction=\"./AddToCartServlet?uid=");
      out.print(userName);
      out.write("&pqty=1\"\n");
      out.write("                                class=\"btn btn-primary\"\n");
      out.write("                                >\n");
      out.write("                                Buy Now\n");
      out.write("                            </button>\n");
      out.write("                            ");
 } else {
      out.write("\n");
      out.write("                            <button\n");
      out.write("                                type=\"submit\"\n");
      out.write("                                formaction=\"./AddToCartServlet?uid=");
      out.print(userName);
      out.write("&pid=");
      out.print(product.getProId());
      out.write("&pqty=0\"\n");
      out.write("                                class=\"btn btn-danger\"\n");
      out.write("                                >\n");
      out.write("                                Remove From Cart\n");
      out.write("                            </button>\n");
      out.write("                            &nbsp;&nbsp;&nbsp;\n");
      out.write("                            <button\n");
      out.write("                                type=\"submit\"\n");
      out.write("                                formaction=\"cartDetails.jsp\"\n");
      out.write("                                class=\"btn btn-success\"\n");
      out.write("                                >\n");
      out.write("                                Checkout\n");
      out.write("                            </button>\n");
      out.write("                           ");
 }
      out.write("\n");
      out.write("                        </form>\n");
      out.write("                        <br />\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("          ");
 } 
      out.write("\n");
      out.write("        </div>\n");
      out.write("        <!-- End of Product Items List -->\n");
      out.write("\n");
      out.write("        ");
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("  <head>\n");
      out.write("    <meta charset=\"utf-8\" />\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\" />\n");
      out.write("    <title>Bootstrap demo</title>\n");
      out.write("    <link\n");
      out.write("      href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css\"\n");
      out.write("      rel=\"stylesheet\"\n");
      out.write("      integrity=\"sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH\"\n");
      out.write("      crossorigin=\"anonymous\"\n");
      out.write("    />\n");
      out.write("\n");
      out.write("    <!--fontawesom link-->\n");
      out.write("    <link\n");
      out.write("      rel=\"stylesheet\"\n");
      out.write("      href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.6.0/css/all.min.css\"\n");
      out.write("    />\n");
      out.write("    <link rel=\"stylesheet\" href=\"\" />\n");
      out.write("  </head>\n");
      out.write("  <body>\n");
      out.write("    <!--footer starts here-->\n");
      out.write("    <div class=\"container-fluid text-white bg-primary p-2\">\n");
      out.write("      <div class=\"container\">\n");
      out.write("        <h2 class=\"text-center\">Contact</h2>\n");
      out.write("        <p class=\"text-center\">We love our fans!</p>\n");
      out.write("        <div class=\"row\">\n");
      out.write("          <div class=\"col-md-4\">\n");
      out.write("            <p><i class=\"fa-solid fa-phone\"></i> Phone: +91 9171825089</p>\n");
      out.write("            <p>\n");
      out.write("              <i class=\"fa-solid fa-envelope\"></i> Email:\n");
      out.write("              sandeepgour597@gmail.com\n");
      out.write("            </p>\n");
      out.write("            <p><i class=\"fa-solid fa-signs-post\"></i> Postal code: 461001</p>\n");
      out.write("          </div>\n");
      out.write("\n");
      out.write("          <div class=\"col-md-8\">\n");
      out.write("            <form action=\"#\">\n");
      out.write("              <div class=\"row\">\n");
      out.write("                <div class=\"col-sm-6 form-group mt-1\">\n");
      out.write("                  <input\n");
      out.write("                    type=\"text\"\n");
      out.write("                    class=\"form-control\"\n");
      out.write("                    placeholder=\"name\"\n");
      out.write("                    required\n");
      out.write("                  />\n");
      out.write("                </div>\n");
      out.write("                <div class=\"col-sm-6 form-group mt-1\">\n");
      out.write("                  <input\n");
      out.write("                    type=\"email\"\n");
      out.write("                    class=\"form-control\"\n");
      out.write("                    placeholder=\"email\"\n");
      out.write("                    required\n");
      out.write("                  />\n");
      out.write("                </div>\n");
      out.write("              </div>\n");
      out.write("              <textarea\n");
      out.write("                name=\"\"\n");
      out.write("                id=\"\"\n");
      out.write("                class=\"form-control mt-1\"\n");
      out.write("                rows=\"5\"\n");
      out.write("                placeholder=\"type your message..\"\n");
      out.write("              ></textarea>\n");
      out.write("              <div class=\"row\">\n");
      out.write("                <div class=\"col-md-12 form-group mt-1\">\n");
      out.write("                  <button type=\"button\" class=\"btn btn-warning\">send</button>\n");
      out.write("                </div>\n");
      out.write("              </div>\n");
      out.write("            </form>\n");
      out.write("          </div>\n");
      out.write("        </div>\n");
      out.write("      </div>\n");
      out.write("    </div>\n");
      out.write("    <!--footer starts here-->\n");
      out.write("    <script\n");
      out.write("      src=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js\"\n");
      out.write("      integrity=\"sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz\"\n");
      out.write("      crossorigin=\"anonymous\"\n");
      out.write("    ></script>\n");
      out.write("  </body>\n");
      out.write("</html>\n");
      out.write("\n");
      out.write("    </body>\n");
      out.write("</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
