package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class register_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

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
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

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
      out.write("  </head>\n");
      out.write("  <body style=\"background-color: #e6ffcc\">\n");
      out.write("    ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "header.jsp", out, false);
      out.write("\n");
      out.write("    <div class=\"bg-warning\" style=\"height: 16px\"></div>\n");
      out.write("    <div class=\"d-flex justify-content-center mt-5\">\n");
      out.write("      <div\n");
      out.write("        class=\"row justify-content-center w-50\"\n");
      out.write("        style=\"\n");
      out.write("          box-shadow: rgba(0, 0, 0, 0.35) 0px 5px 15px;\n");
      out.write("          background-color: #e6ffcc;\n");
      out.write("        \"\n");
      out.write("      >\n");
      out.write("        <h2 class=\"text-primary text-center p-2\">Registration Form</h2>\n");
      out.write("        <form action=\"#\" class=\"\">\n");
      out.write("          <div class=\"row\">\n");
      out.write("            <div class=\"col-sm-6 form-group\">\n");
      out.write("              <label for=\"name\">Name</label>\n");
      out.write("              <input type=\"text\" class=\"form-control\" required name=\"name\" />\n");
      out.write("            </div>\n");
      out.write("            <div class=\"col-sm-6 form-group\">\n");
      out.write("              <label for=\"email\">Email</label>\n");
      out.write("              <input type=\"email\" class=\"form-control\" name=\"email\" required />\n");
      out.write("            </div>\n");
      out.write("          </div>\n");
      out.write("          <label for=\"address\">Address</label>\n");
      out.write("          <textarea\n");
      out.write("            name=\"address\"\n");
      out.write("            id=\"\"\n");
      out.write("            class=\"form-control\"\n");
      out.write("            rows=\"5\"\n");
      out.write("          ></textarea>\n");
      out.write("          <div class=\"row\">\n");
      out.write("            <div class=\"col-sm-6 form-group\">\n");
      out.write("              <label for=\"Mobile\">Mobile</label>\n");
      out.write("              <input\n");
      out.write("                type=\"number\"\n");
      out.write("                class=\"form-control\"\n");
      out.write("                name=\"Mobile\"\n");
      out.write("                min=\"1\"\n");
      out.write("                required\n");
      out.write("              />\n");
      out.write("            </div>\n");
      out.write("            <div class=\"col-sm-6 form-group\">\n");
      out.write("              <label for=\"pin\">Pin Code</label>\n");
      out.write("              <input\n");
      out.write("                type=\"number\"\n");
      out.write("                class=\"form-control\"\n");
      out.write("                name=\"pin\"\n");
      out.write("                min=\"1\"\n");
      out.write("                required\n");
      out.write("              />\n");
      out.write("            </div>\n");
      out.write("          </div>\n");
      out.write("          <div class=\"row\">\n");
      out.write("            <div class=\"col-sm-6 form-group\">\n");
      out.write("              <label for=\"Password\">Password</label>\n");
      out.write("              <input\n");
      out.write("                type=\"password\"\n");
      out.write("                class=\"form-control\"\n");
      out.write("                name=\"Password\"\n");
      out.write("                required\n");
      out.write("              />\n");
      out.write("            </div>\n");
      out.write("            <div class=\"col-sm-6 form-group\">\n");
      out.write("              <label for=\"confpass\">Confirm Password</label>\n");
      out.write("              <input\n");
      out.write("                type=\"password\"\n");
      out.write("                class=\"form-control\"\n");
      out.write("                name=\"confpass\"\n");
      out.write("                required\n");
      out.write("              />\n");
      out.write("            </div>\n");
      out.write("          </div>\n");
      out.write("          <div class=\"row\">\n");
      out.write("            <div class=\"col-sm-6 form-group p-3 text-center\">\n");
      out.write("              <input type=\"reset\" class=\"btn btn-danger\" value=\"Reset\" />\n");
      out.write("            </div>\n");
      out.write("            <div class=\"col-sm-6 form-group p-3 text-center\">\n");
      out.write("              <input type=\"submit\" class=\"btn btn-primary\" value=\"Register\" />\n");
      out.write("            </div>\n");
      out.write("          </div>\n");
      out.write("        </form>\n");
      out.write("      </div>\n");
      out.write("    </div>\n");
      out.write("    <div\n");
      out.write("      class=\"bg-primary mt-5\"\n");
      out.write("      style=\"height: 45px; color: white; position: sticky\"\n");
      out.write("    >\n");
      out.write("      <h2 class=\"text-center\">Contact</h2>\n");
      out.write("    </div>\n");
      out.write("    ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "footer.jsp", out, false);
      out.write("\n");
      out.write("    <script\n");
      out.write("      src=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js\"\n");
      out.write("      integrity=\"sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz\"\n");
      out.write("      crossorigin=\"anonymous\"\n");
      out.write("    ></script>\n");
      out.write("  </body>\n");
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
