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
    <body style="background-color: #e6ffcc">
        <jsp:include page="header.jsp"/>
        <%
            String message = (String) request.getAttribute("message");
        %> 
        <div class="bg-warning" style="height: 16px"></div>
        <div class="d-flex justify-content-center mt-5">
            <div
                class="row justify-content-center w-50"
                style="
                box-shadow: rgba(0, 0, 0, 0.35) 0px 5px 15px;
                background-color: #e6ffcc;
                "
                >
                <div class="text-center"> 
                        <h3 class="text-primary">Registration Form</h3> 
                        <%
                            if (message != null) {
                        %> 
                        <p style="color: red;"> 
                            <%=message%> 
                        </p> 
                        <%
                            }
                        %> 
                    </div> 
                <form action="./RegistrationServlet" method="POST">
                    <div class="row">
                        <div class="col-sm-6 form-group">
                            <label for="name">Name</label>
                            <input type="text" class="form-control" required name="name" />
                        </div>
                        <div class="col-sm-6 form-group">
                            <label for="email">Email</label>
                            <input type="email" class="form-control" name="email" required />
                        </div>
                    </div>
                    <label for="address">Address</label>
                    <textarea
                        name="address"
                        id=""
                        class="form-control"
                        rows="5"
                        ></textarea>
                    <div class="row">
                        <div class="col-sm-6 form-group">
                            <label for="Mobile">Mobile</label>
                            <input
                                type="number"
                                class="form-control"
                                name="mobile"
                                min="1"
                                required
                                />
                        </div>
                        <div class="col-sm-6 form-group">
                            <label for="pin">Pin Code</label>
                            <input
                                type="number"
                                class="form-control"
                                name="pin"
                                min="1"
                                required
                                />
                        </div>
                    </div>
                    <div class="row">
                        <div class="col-sm-6 form-group">
                            <label for="Password">Password</label>
                            <input
                                type="password"
                                class="form-control"
                                name="password"
                                required
                                />
                        </div>
                        <div class="col-sm-6 form-group">
                            <label for="confpass">Confirm Password</label>
                            <input
                                type="password"
                                class="form-control"
                                name="confpass"
                                required
                                />
                        </div>
                    </div>
                    <div class="row">
                        <div class="col-sm-6 form-group p-3 text-center">
                            <input type="reset" class="btn btn-danger" value="Reset" />
                        </div>
                        <div class="col-sm-6 form-group p-3 text-center">
                            <input type="submit" class="btn btn-primary" value="Register" />
                        </div>
                    </div>
                </form>
            </div>
        </div>
        <div
            class="bg-primary mt-5"
            style="height: 45px; color: white; position: sticky"
            >
        </div>
        <jsp:include page="footer.jsp"/>
        <script
            src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"
            integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz"
            crossorigin="anonymous"
        ></script>
    </body>
</html>
