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
    <link rel="stylesheet" href="style.css" />
  </head>
  <body>
    <jsp:include page="header.jsp"/>
    <%
        String message=request.getParameter("message");
    %>
    <div class="container mt-2 mb-2">
      <div
        class="row justify-content-center align-items-center"
        style="height: 100vh"
      >
        <form action="./LoginServlet" class="col-md-4 myform" method="post">
          <div class="text-center mt-3">
            <h2 class="text-primary">Login Form</h2>
            <%
                if(message!=null){ %>
                <p style="color:crimson;"><%=message%></p>
                <%
                }
                %>
               
          </div>

          <div class="row mt-3">
            <div class="col-md-12 form-group">
              <label for="user_name">Username</label>
              <input type="text" name="username" class="form-control" id="user_name" />
            </div>
          </div>
          <div class="row mt-3">
            <div class="col-md-12 form-group">
              <label for="user_password">Password</label>
              <input
                type="password"
                name="password"
                class="form-control"
                id="user_password"
              />
            </div>
          </div>
          <div class="row mt-3">
            <div class="col-md-12 form-group">
              <label for="login_as">Login As </label>
              <select name="usertype" id="login_as" class="form-control">
                <option value="customer">Customer</option>
                <option value="admin">Admin</option>
              </select>
            </div>
          </div>
          <div class="row">
            <div class="col-md-12 text-center p-3">
              <input type="submit" class="btn btn-primary" value="Login" />
            </div>
          </div>
        </form>
      </div>
    </div>
    <jsp:include page="footer.jsp"/>
    <script
      src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"
      integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz"
      crossorigin="anonymous"
    ></script>
  </body>
</html>
