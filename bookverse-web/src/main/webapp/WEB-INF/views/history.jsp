<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/27/2026
  Time: 10:15 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="History"/>
</jsp:include>

<table>
    <c:forEach var="loan" items="${loans}">
        <c:if test="${empty param.email or param.email == loan.email}">
            <tr>
                <td><c:out value="${loan.title}"/></td>
                <td><c:out value="${loan.email}"/></td>
                <td>Returned</td>
            </tr>
        </c:if>
    </c:forEach>
</table>

<jsp:include page="common/footer.jsp"/>
