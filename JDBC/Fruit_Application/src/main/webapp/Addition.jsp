<!DOCTYPE html>
<html>

<head>
    <title>Addition</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <div class="container mt-5 d-flex justify-content-center">

        <div class="border border-primary border-2 rounded p-4 w-50">

            <h2 class="m-3 text-secondary">
                Addition of Two Numbers
            </h2>

            <form action="add" method="get">

                <input type="text" name="num1"
                       class="form-control"
                       placeholder="Enter first number">

                <br>

                <input type="text" name="num2"
                       class="form-control"
                       placeholder="Enter second number">

                <br>

                <input type="submit" value="Submit"
                       class="btn btn-success">

            </form>

            <%
            if (request.getAttribute("sum") != null) {
            %>

                <h3 class="text-dark" mt-3">
                    Result: <%= request.getAttribute("sum") %>
                </h3>

            <%
            }
            %>

        </div>

    </div>

</body>
</html>