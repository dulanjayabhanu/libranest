package lk.dulanjaya.app.web.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lk.dulanjaya.app.core.models.Role;
import lk.dulanjaya.app.core.models.User;

import java.io.IOException;
import java.util.Set;

@WebFilter("/app/*")
public class AuthFilter extends HttpFilter {

    private static final Set<String> LIBRARIAN_PATH = Set.of(
            "/members",
            "/book-from",
            "/book-save",
            "/book-delete",
            "/announcement-save",
            "/announcement-delete"
    );

    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException
    {
        HttpSession session = request.getSession(false);
        boolean loggedIn = (null != session && null != session.getAttribute("user"));

        String path = String.valueOf(request.getPathInfo());

        // check if the user already logged in
        if (!loggedIn && !path.equals("/login") && !path.equals("/register")) {
            response.sendRedirect(
                    String.format("%s/app/login", request.getContextPath())
            );

        } else if (LIBRARIAN_PATH.contains(path) &&
                (!loggedIn || ((User)session.getAttribute("user")).getRole() != Role.LIBRARIAN)
        ) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);

        } else {
            chain.doFilter(request, response);
        }
    }

}
