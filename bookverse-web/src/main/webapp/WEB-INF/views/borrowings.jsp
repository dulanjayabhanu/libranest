<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/27/2026
  Time: 9:49 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="bv" uri="bookverse" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="Borrowings"/>
</jsp:include>

<table>
    <c:forEach var="loan" items="${loans}">
        <tr>
            <td><c:out value="${loan.title}"/></td>
            <td><c:out value="${loan.email}"/></td>
            <td>Due: ${loan.dueDate} (<bv:dueStatus date="${loan.dueDate}"/>)</td>
            <c:if test="${sessionScope.user.role == 'LIBRARIAN'}">
                <td>
                    <form method="post" action="${pageContext.request.contextPath}/app/loan-status">
                        <input type="hidden" name="id" value="${loan.id}">
                        <button name="status" value="RETURNED">Return</button>
                    </form>
                </td>
            </c:if>
        </tr>
    </c:forEach>
</table>

<jsp:include page="common/footer.jsp"/>
