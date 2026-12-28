<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/26/2026
  Time: 7:10 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="Login"/>
</jsp:include>

<t:message text="${error}"/>

<form method="post" action="${pageContext.request.contextPath}/app/login">
    <p>Email: <input type="email" name="email" value="<c:out value='${cookie.lastEmail.value}'/>" required></p>
    <p>Password: <input type="password" name="password" required></p>
    <button type="submit">Login</button>
</form>

<a href="${pageContext.request.contextPath}/app/register">Register</a>

<jsp:include page="common/footer.jsp"/>
