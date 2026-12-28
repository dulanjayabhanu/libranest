<%@ tag body-content="scriptless" %>
<%@ attribute name="heading" fragment="true" required="true" %>
<div class="panel">
    <h3><jsp:invoke fragment="heading"/></h3>
    <jsp:doBody/>
</div>