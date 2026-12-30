<%--
  Created by IntelliJ IDEA.
  User: Dulanjaya
  Date: 12/26/2026
  Time: 7:09 PM
  To change this template use File | Settings | File Templates.
--%>
</main>
<footer>&copy; 2026 ${initParam.libraryName}. All rights reserved.</footer>
<script>
    document.querySelectorAll('nav a').forEach(a => {
        if (a.pathname === location.pathname) a.setAttribute('aria-current', 'page');
    });
</script>
</body>
</html>
