<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/26/2026
  Time: 11:52 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="Details"/>
</jsp:include>

<h3><c:out value="${book.title}"/></h3>
<p>Author: <c:out value="${book.author}"/></p>
<p>Type: <c:out value="${book.type}"/></p>
<p>Available copies: ${book.copies}</p>

<c:if test="${sessionScope.user.role == 'LIBRARIAN'}">
    <a href="${pageContext.request.contextPath}/app/book-form?id=${book.id}">Edit</a>
    <form method="post" action="${pageContext.request.contextPath}/app/book-delete">
        <input type="hidden" name="id" value="${book.id}">
        <button type="submit">Delete</button>
    </form>
</c:if>

<t:message text="${error}"/>
<c:if test="${sessionScope.user.role == 'MEMBER'}">
    <form method="post" action="${pageContext.request.contextPath}/app/reserve">
        <input type="hidden" name="id" value="${book.id}">
        <button type="submit">Reserve</button>
    </form>
</c:if>

<jsp:include page="common/footer.jsp"/>
