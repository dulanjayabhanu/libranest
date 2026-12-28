<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/27/2026
  Time: 10:16 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="Announcements"/>
</jsp:include>

<c:forEach var="item" items="${announcements}">
    <t:panel>
        <jsp:attribute name="heading"><c:out value="${item.title}"/> (${item.date})</jsp:attribute>
        <jsp:body><p><c:out value="${item.message}"/></p></jsp:body>
    </t:panel>
    <c:if test="${sessionScope.user.role == 'LIBRARIAN'}">
        <form method="post" action="${pageContext.request.contextPath}/app/announcement-delete">
            <input type="hidden" name="id" value="${item.id}">
            <button type="submit">Delete</button>
        </form>
    </c:if>
</c:forEach>

<c:if test="${sessionScope.user.role == 'LIBRARIAN'}">
    <form method="post" action="${pageContext.request.contextPath}/app/announcement-save">
        <p><input name="title" placeholder="Title" required></p>
        <p><textarea name="message" placeholder="Message" required></textarea></p>
        <button type="submit">Post</button>
    </form>
</c:if>

<jsp:include page="common/footer.jsp"/>
