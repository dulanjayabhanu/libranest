<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/26/2026
  Time: 9:02 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="Register"/>
</jsp:include>

<jsp:useBean id="form" class="lk.jiat.app.core.models.User" scope="request"/>
<jsp:setProperty name="form" property="name"/>
<jsp:setProperty name="form" property="email"/>

<t:message text="${error}"/>
<form method="post" action="${pageContext.request.contextPath}/app/register">
    <p>Name: <input name="name" value="<c:out value='${form.name}'/>" required></p>
    <p>Email: <input type="email" name="email" value="<c:out value='${form.email}'/>" required></p>
    <p>Password: <input type="password" name="password" required></p>
    <button type="submit">Register</button>
</form>

<jsp:include page="common/footer.jsp"/>
