<%--
  Created by IntelliJ IDEA.
  User: Dulanjaya
  Date: 12/26/2026
  Time: 7:08 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="pageTitle" value="${param.title}" scope="page"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title><c:out value="${pageScope.pageTitle}"/> | ${initParam.libraryName}</title>
    <link rel="stylesheet" href="${ctx}/assets/style.css">
</head>
<body>
<header>
    <strong class="brand">${initParam.libraryName}</strong>
    <nav>
        <c:choose>
            <c:when test="${not empty sessionScope.user}">
                <a href="${ctx}/app/dashboard">Dashboard</a>
                <a href="${ctx}/app/books">Books</a>
                <a href="${ctx}/app/reservations">Reservations</a>
                <a href="${ctx}/app/borrowings">Borrowings</a>
                <a href="${ctx}/app/history">History</a>
                <a href="${ctx}/app/announcements">Announcements</a>
                <c:if test="${sessionScope.user.role == 'LIBRARIAN'}">
                    <a href="${ctx}/app/members">Members</a>
                </c:if>
                <a href="${ctx}/app/logout">Logout</a>
            </c:when>
            <c:otherwise>
                <a href="${ctx}/app/login">Login</a>
                <a href="${ctx}/app/register">Register</a>
            </c:otherwise>
        </c:choose>
    </nav>
</header>
<main>
<h1><c:out value="${pageScope.pageTitle}"/></h1>