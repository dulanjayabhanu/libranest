<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/26/2026
  Time: 11:53 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="Item Form"/>
</jsp:include>

<jsp:useBean id="book" class="lk.jiat.app.core.models.Book" scope="request"/>

<t:message text="${error}"/>
<form method="post" action="${pageContext.request.contextPath}/app/book-save">
    <input type="hidden" name="id" value="${book.id}">
    <p>Title: <input name="title" value="<c:out value='${book.title}'/>" required></p>
    <p>Author: <input name="author" value="<c:out value='${book.author}'/>" required></p>
    <p>Type:
        <select name="type">
            <c:forEach var="type" items="${['BOOK', 'JOURNAL', 'MAGAZINE']}">
                <option ${book.type == type ? 'selected' : ''}>${type}</option>
            </c:forEach>
        </select>
    </p>
    <p>Copies: <input type="number" name="copies" min="0" value="${book.copies}" required></p>
    <button type="submit">Save</button>
</form>

<jsp:include page="common/footer.jsp"/>
