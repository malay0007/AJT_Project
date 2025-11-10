<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html><html><head><meta charset="UTF-8"><title>Form</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"></head>
<body class="bg-light"><div class="container py-4"><h2><c:out value="${action=='create'?'Add':'Edit'}"/> Student</h2>
<form method="post" action="${pageContext.request.contextPath}/students">
<input type="hidden" name="action" value="${action}"><c:if test="${action=='update'}">
<input type="hidden" name="id" value="${student.id}"></c:if>
<div class="mb-3"><label>Name</label><input class="form-control" name="name" value="${student.name}" required></div>
<div class="mb-3"><label>Email</label><input class="form-control" type="email" name="email" value="${student.email}" required></div>
<div class="mb-3"><label>Course</label><input class="form-control" name="course" value="${student.course}" required></div>
<div class="mb-3"><label>DOB</label><input class="form-control" type="date" name="dob" value="${student.dob}" required></div>
<button class="btn btn-success" type="submit">Save</button>
<a class="btn btn-secondary" href="${pageContext.request.contextPath}/students/list">Cancel</a>
</form></div></body></html>
