package lk.dulanjaya.app.web.controllers;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.dulanjaya.app.core.models.*;
import lk.dulanjaya.app.core.services.AnnouncementSession;
import lk.dulanjaya.app.core.services.BookSession;
import lk.dulanjaya.app.core.services.LoanSession;
import lk.dulanjaya.app.core.services.UserSession;

import java.io.IOException;
import java.util.Objects;

@WebServlet("/app/*")
public class AppController extends HttpServlet {

    @EJB
    private UserSession userSession;
    @EJB
    private BookSession bookSession;
    @EJB
    private LoanSession loanSession;
    @EJB
    private AnnouncementSession announcementSession;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        switch (String.valueOf(request.getPathInfo())) {
            case "/login":
                view("login", request, response);
                break;

            case "/dashboard":
                view("dashboard", request, response);
                break;

            case "/logout":
                request.getSession().invalidate();
                response.sendRedirect(
                        String.format("%s/app/login", request.getContextPath())
                );
                break;

            case "/register":
                view("register", request, response);
                break;

            case "/members":
                // include members to the current request
                request.setAttribute("members", userSession.getMembers());
                view("members", request, response);
                break;

            case "/books":
                request.setAttribute("books", bookSession.searchBooks(
                        request.getParameter("keyword"),
                        request.getParameterValues("type")
                ));
                view("books", request, response);
                break;

            case "/book", "/book-form":
                Book book = bookSession.getBook(toNumber(request.getParameter("id")));
                // check if the request coming from the from submission
                boolean form = request.getPathInfo().equals("/book-form");

                if (null == book && !form) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }

                request.setAttribute("book", book);
                view((form ? "book-form" : "book-details"), request, response);
                break;

            case "/reservations":
                request.setAttribute(
                        "loans",
                        loanSession.getLoans(currentUser(request), LoanStatus.RESERVED)
                );
                view("reservations", request, response);
                break;

            case "/borrowings":
                request.setAttribute(
                        "loans",
                        loanSession.getLoans(currentUser(request), LoanStatus.BORROWED)
                );
                view("borrowings", request, response);
                break;

            case "/history":
                request.setAttribute(
                        "loans",
                        loanSession.getLoans(currentUser(request), LoanStatus.RETURNED)
                );
                view("history", request, response);
                break;

            case "/announcements":
                request.setAttribute("announcements", announcementSession.getAnnouncements());
                view("announcements", request, response);
                break;

            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        switch (String.valueOf(request.getPathInfo())) {
            case "/login":
                login(request, response);
                break;

            case "/register":
                register(request, response);
                break;

            case "/members":
                userSession.changeMemberStatus(request.getParameter("email"));
                response.sendRedirect(
                        String.format("%s/app/members", request.getContextPath())
                );
                break;

            case "/book-save":
                saveBook(request, response);
                break;

            case "/book-delete":
                bookSession.removeBook(toNumber(request.getParameter("id")));
                response.sendRedirect(
                        String.format("%s/app/books", request.getContextPath())
                );
                break;

            case "/reserve":
                int id = toNumber(request.getParameter("id"));
                if (loanSession.reserveBook(currentUser(request), id)) {
                    response.sendRedirect(
                            String.format("%s/app/reservations", request.getContextPath())
                    );

                } else {
                    request.setAttribute("error", "No copies available or limit reached");
                    request.setAttribute("book", bookSession.getBook(id));
                    view("book-details", request, response);
                }
                break;

            case "/loan-status":
                loanSession.changeStatus(
                        currentUser(request),
                        toNumber(request.getParameter("id")),
                        LoanStatus.valueOf(request.getParameter("status"))
                );
                response.sendRedirect(
                        String.format("%s/app/reservations", request.getContextPath())
                );
                break;

            case "/announcement-save":
                String title = Objects.toString(request.getParameter("title"), "").trim();
                String message = Objects.toString(request.getParameter("message"), "").trim();

                if (!title.isEmpty() && !message.isEmpty())
                    announcementSession.addAnnouncement(new Announcement(title, message));

                response.sendRedirect(
                        String.format("%s/app/announcements", request.getContextPath())
                );
                break;

            case "/announcement-delete":
                announcementSession.removeAnnouncement(toNumber(request.getParameter("id")));
                response.sendRedirect(
                        String.format("%s/app/announcements", request.getContextPath())
                );
                break;

            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void login(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        String email = request.getParameter("email");

        if (userSession.validationUser(email, request.getParameter("password"))) {
            request.getSession().setAttribute("user", userSession.getUserByEmail(email));

            // add the cookie with last email
            Cookie cookie = new Cookie("lastEmail", email);
            cookie.setHttpOnly(true);
            cookie.setPath(request.getContextPath());
            response.addCookie(cookie);

            // application scope
            synchronized(getServletContext()) {
                Integer count = (Integer) getServletContext().getAttribute("loginCount");
                getServletContext().setAttribute(
                        "loginCount",
                        null == count ? 1 : count + 1
                );
            }

            response.sendRedirect(
                    String.format("%s/app/dashboard", request.getContextPath())
            );

        } else {
            request.setAttribute("error", "Invalid email or password");
            view("login", request, response);
        }
    }

    private void register(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        String name = Objects.toString(request.getParameter("name"), "").trim();
        String email = Objects.toString(request.getParameter("email"), "").trim();
        String password = Objects.toString(request.getParameter("password"), "");

        if (!name.matches("[A-Za-z ]{2,50}") ||
                !email.matches("[^@\\s<>]+@[^@\\s<>]+") ||
                password.length() < 6)
        {
            request.setAttribute("error", "Enter a valid name, email and password (6+ characters)");

        } else if (!userSession.registerUser(
                new User(
                        name,
                        email,
                        password,
                        Role.MEMBER
                )
        )) {
            request.setAttribute("error", "Email already registered");

        } else {
            response.sendRedirect(
                    String.format("%s/app/login", request.getContextPath())
            );
            return;
        }

        view("register", request, response);
    }

    private void saveBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        // construct the book
        Book book = new Book(
                toNumber(request.getParameter("id")),
                Objects.toString(request.getParameter("title"), "").trim(),
                Objects.toString(request.getParameter("author"), "").trim(),
                request.getParameter("type"),
                toNumber(request.getParameter("copies"))
        );

        // validate the book
        if (book.getTitle().isEmpty() ||
                book.getAuthor().isEmpty() ||
                book.getCopies() < 0
        ) {
            request.setAttribute("error", "Title, author, and copies are required");
            request.setAttribute("book", book);
            view("book-form", request, response);
            return;
        }
        bookSession.saveBook(book);
        response.sendRedirect(
                String.format("%s/app/books", request.getContextPath())
        );
    }

    private User currentUser(HttpServletRequest request) {
        return (User) request.getSession().getAttribute("user");
    }

    private void view(String name, HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        request
                .getRequestDispatcher(
                        String.format("/WEB-INF/views/%s.jsp", name)
                )
                .forward(request, response);
    }

    private int toNumber(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

}
