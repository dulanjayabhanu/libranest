<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/27/2026
  Time: 9:48 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="Reservations"/>
</jsp:include>

<table>
    <c:forEach var="loan" items="${loans}">
        <tr>
            <td><c:out value="${loan.title}"/></td>
            <td><c:out value="${loan.email}"/></td>
            <td>
                <form method="post" action="${pageContext.request.contextPath}/app/loan-status">
                    <input type="hidden" name="id" value="${loan.id}">
                    <c:choose>
                        <c:when test="${sessionScope.user.role == 'LIBRARIAN'}">
                            <button name="status" value="BORROWED">Issue</button>
                            <button name="status" value="REJECTED">Reject</button>
                        </c:when>
                        <c:otherwise>
                            <button name="status" value="CANCELLED">Cancel</button>
                        </c:otherwise>
                    </c:choose>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<jsp:include page="common/footer.jsp"/>
