<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/26/2026
  Time: 7:08 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <c:set var="pageTitle" value="${param.title}" scope="page"/>
    <title><c:out value="${pageScope.pageTitle}"/> | ${initParam.libraryName}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<h2>BookVerse</h2>
<c:if test="${not empty sessionScope.user}">
    <nav>
        <a href="${pageContext.request.contextPath}/app/dashboard">Dashboard</a>
        <c:if test="${sessionScope.user.role == 'LIBRARIAN'}">
            <a href="${pageContext.request.contextPath}/app/members">Members</a>
        </c:if>
        <a href="${pageContext.request.contextPath}/app/books">Books</a>
        <a href="${pageContext.request.contextPath}/app/reservations">Reservations</a>
        <a href="${pageContext.request.contextPath}/app/borrowings">Borrowings</a>
        <a href="${pageContext.request.contextPath}/app/history">History</a>
        <a href="${pageContext.request.contextPath}/app/announcements">Announcements</a>
        <a href="${pageContext.request.contextPath}/app/logout">Logout</a>
    </nav>
</c:if>
