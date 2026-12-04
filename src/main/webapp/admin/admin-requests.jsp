
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">

    <h1>Admin Dashboard</h1>

    <p>Manage Contact Us Requests</p>

    <form action="${pageContext.request.contextPath}/admin/logout"
          method="post">
        <button type="submit">Logout</button>
    </form>

    <hr>

    <!-- ACTIVE REQUESTS -->

    <h2>Active Requests</h2>

    <c:if test="${empty activeRequests}">
        <p>No active contact requests found.</p>
    </c:if>

    <c:forEach var="contact" items="${activeRequests}">

        <div class="contact-card">

            <h3><c:out value="${contact.fullName}"/></h3>

            <p>
                <strong>Email:</strong>
                <c:out value="${contact.email}"/>
            </p>

            <p>
                <strong>Message:</strong>
                <c:out value="${contact.message}"/>
            </p>

            <p>
                <strong>Submitted:</strong>
                <c:out value="${contact.createdAt}"/>
            </p>

            <form action="${pageContext.request.contextPath}/admin/contactus/archive"
                  method="post">

                <input type="hidden"
                       name="id"
                       value="${contact.id}">

                <button type="submit">Archive</button>

            </form>

        </div>

        <hr>

    </c:forEach>


    <!-- ARCHIVED REQUESTS -->

    <h2>Archived Requests</h2>

    <c:if test="${empty archivedRequests}">
        <p>No archived contact requests found.</p>
    </c:if>

    <c:forEach var="contact" items="${archivedRequests}">

        <div class="contact-card">

            <h3><c:out value="${contact.fullName}"/></h3>

            <p>
                <strong>Email:</strong>
                <c:out value="${contact.email}"/>
            </p>

            <p>
                <strong>Message:</strong>
                <c:out value="${contact.message}"/>
            </p>

            <p>
                <strong>Submitted:</strong>
                <c:out value="${contact.createdAt}"/>
            </p>

            <p><strong>Status:</strong> Archived</p>

        </div>

        <hr>

    </c:forEach>

    <a href="${pageContext.request.contextPath}/contactus">
        Back to Contact Us
    </a>

</div>

</body>
</html>
