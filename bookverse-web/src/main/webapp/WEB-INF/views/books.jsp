<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/26/2026
  Time: 11:44 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="bv" uri="bookverse" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="Books"/>
</jsp:include>

<form action="${pageContext.request.contextPath}/app/books">
    <input name="keyword" value="<c:out value='${param.keyword}'/>" placeholder="Title">
    <c:forEach var="type" items="${['BOOK', 'JOURNAL', 'MAGAZINE']}">
        <c:set var="checked" value=""/>
        <c:forEach var="selected" items="${paramValues['type']}">
            <c:if test="${selected == type}"><c:set var="checked" value="checked"/></c:if>
        </c:forEach>
        <label><input type="checkbox" name="type" value="${type}" ${checked}> ${type}</label>
    </c:forEach>
    <button type="submit">Search</button>
</form>

<bv:role name="LIBRARIAN">
    <a href="${pageContext.request.contextPath}/app/book-form">Add item</a>
</bv:role>

<ul>
    <c:forEach var="item" items="${requestScope.books}">
        <li><a href="${pageContext.request.contextPath}/app/book?id=${item.id}"><c:out value="${item.title}"/></a> (${item.type})</li>
    </c:forEach>
</ul>

<jsp:include page="common/footer.jsp"/>
