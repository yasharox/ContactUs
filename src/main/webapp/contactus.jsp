
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Contact Us</title>


    <link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <div class="container">

        <h1>Contact Us</h1>

        <p>Send us your message. We will get back to you.</p>

        <!-- Success Message -->
        <%
            String successMessage =
                (String) request.getAttribute("successMessage");

            if (successMessage != null) {
        %>
            <p style="color: green;">
                <%= successMessage %>
            </p>
        <%
            }
        %>

        <!-- Error Message -->
        <%
            String errorMessage =
                (String) request.getAttribute("errorMessage");

            if (errorMessage != null) {
        %>
            <p style="color: red;">
                <%= errorMessage %>
            </p>
        <%
            }
        %>

        <!-- Contact Form -->
        <form action="${pageContext.request.contextPath}/contactus"
              method="post">

            <label for="fullName">Full Name</label>

            <input
                type="text"
                id="fullName"
                name="fullName"
                placeholder="Enter your full name"
                required
            >

            <label for="email">Email Address</label>

            <input
                type="email"
                id="email"
                name="email"
                placeholder="Enter your email"
                required
            >

            <label for="message">Message</label>

            <textarea
                id="message"
                name="message"
                placeholder="Enter your message"
                rows="5"
                required
            ></textarea>

            <button type="submit">Submit</button>

        </form>

    </div>

</body>
</html>
