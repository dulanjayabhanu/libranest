<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/27/2026
  Time: 11:11 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="Error"/>
</jsp:include>

<p class="error">Something went wrong (${requestScope['jakarta.servlet.error.status_code']}).</p>

<jsp:include page="common/footer.jsp"/>
