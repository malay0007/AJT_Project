<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Students</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

<nav class="navbar navbar-dark bg-dark">
    <div class="container-fluid">
        <span class="navbar-brand">Student Management</span>

        <c:choose>
            <c:when test="${not empty sessionScope.user}">
                <span class="text-white me-3">Welcome, ${sessionScope.user.fullName}</span>
                <a href="${pageContext.request.contextPath}/auth/logout" class="btn btn-outline-light btn-sm">Logout</a>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/auth/login" class="btn btn-outline-light btn-sm">Login</a>
            </c:otherwise>
        </c:choose>
    </div>
</nav>

<div class="container py-4">

    <!-- Search -->
    <form class="row g-2 mb-3" method="get" action="${pageContext.request.contextPath}/students/list">
        <div class="col-auto">
            <input class="form-control" name="q" placeholder="Search name, email, course" value="${q}">
        </div>
        <div class="col-auto">
            <button class="btn btn-outline-primary">Search</button>
            <a href="${pageContext.request.contextPath}/students/list" class="btn btn-outline-secondary">Clear</a>
        </div>
    </form>

    <c:if test="${not empty sessionScope.user}">
        <a href="${pageContext.request.contextPath}/students/new" class="btn btn-primary mb-3">Add Student</a>
    </c:if>

    <c:if test="${empty students}">
        <div class="alert alert-info">No students found.</div>
    </c:if>

    <c:if test="${not empty students}">
        <table class="table table-bordered table-striped bg-white">
            <thead class="table-light">
            <tr>
                <th>ID</th><th>Name</th><th>Email</th><th>Course</th><th>DOB</th><th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="s" items="${students}">
                <tr>
                    <td>${s.id}</td>
                    <td>${s.name}</td>
                    <td>${s.email}</td>
                    <td>${s.course}</td>
                    <td>${s.dob}</td>
                    <td>
                        <c:if test="${not empty sessionScope.user}">
                            <a class="btn btn-warning btn-sm" href="${pageContext.request.contextPath}/students/edit?id=${s.id}">Edit</a>
                            <a class="btn btn-danger btn-sm" href="${pageContext.request.contextPath}/students/delete?id=${s.id}"
                               onclick="return confirm('Delete this student?')">Delete</a>
                        </c:if>
                        <c:if test="${empty sessionScope.user}">
                            <span class="text-muted">Login to edit</span>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>

</div>

</body>
</html>
