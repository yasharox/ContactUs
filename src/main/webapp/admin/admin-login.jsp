
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="container">
        <h1>Admin Login</h1>

        <form action="${pageContext.request.contextPath}/admin/login" method="post">

            <div class="form-group">
                <label for="username">Username</label>
                <input type="text" id="username" name="username"
                       placeholder="Enter username" required>
            </div>

            <div class="form-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password"
                       placeholder="Enter password" required>
            </div>

            <button type="submit">Login</button>

        </form>

        <% if ("1".equals(request.getParameter("error"))) { %>
            <p class="error">Invalid username or password.</p>
        <% } %>

        <a href="${pageContext.request.contextPath}/contactus">
            Back to Contact Us
        </a>
    </div>

</body>
</html>
