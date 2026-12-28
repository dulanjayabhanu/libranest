<%--
  Created by IntelliJ IDEA.
  User: <developer-name>
  Date: 12/26/2026
  Time: 9:06 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp">
    <jsp:param name="title" value="Members"/>
</jsp:include>

<table>
    <c:forEach var="member" items="${requestScope.members}">
        <tr>
            <td><c:out value="${member.name}"/></td>
            <td><c:out value="${member.email}"/></td>
            <td>${member.active ? 'Active' : 'Inactive'}</td>
            <td>
                <c:url var="historyUrl" value="/app/history">
                    <c:param name="email" value="${member.email}"/>
                </c:url>
                <a href="${historyUrl}">History</a>
            </td>
            <td>
                <form method="post" action="${pageContext.request.contextPath}/app/members">
                    <input type="hidden" name="email" value="<c:out value='${member.email}'/>">
                    <button type="submit">Change status</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<jsp:include page="common/footer.jsp"/>
