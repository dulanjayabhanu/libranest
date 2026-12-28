<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/26/2026
  Time: 7:11 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="Dashboard"/>
</jsp:include>

<jsp:useBean id="user" class="lk.jiat.app.core.models.User" scope="session"/>
<p>Welcome, <jsp:getProperty name="user" property="name"/> (<jsp:getProperty name="user" property="role"/>)</p>

<c:if test="${sessionScope.user.role == 'LIBRARIAN'}">
    <h3>System Information</h3>
    <p>Total logins: ${applicationScope.loginCount}</p>
    <p>Browser: <c:out value="${header['User-Agent']}"/></p>
    <p>Language: <c:out value="${headerValues['Accept-Language'][0]}"/></p>
</c:if>

<jsp:include page="common/footer.jsp"/>
