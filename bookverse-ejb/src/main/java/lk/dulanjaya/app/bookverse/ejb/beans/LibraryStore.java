package lk.dulanjaya.app.bookverse.ejb.beans;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import lk.dulanjaya.app.core.models.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Singleton
public class LibraryStore {

    private final Map<String, User> users = new HashMap<>();
    private final Map<Integer, Book> books = new HashMap<>();
    private final Map<Integer, Loan> loans = new HashMap<>();
    private final Map<Integer, Announcement> announcements = new HashMap<>();

    private int nextBookId = 1;
    private int nextLoanId = 1;
    private int nextAnnouncementId = 1;

    @PostConstruct
    public void init() {
        // initialize default admin and member
        addUser(
                new User(
                        "Librarian",
                        "admin@gmail.com",
                        "admin123",
                        Role.LIBRARIAN
                )
        );
        addUser(
                new User(
                        "Sahan",
                        "sahan@gmail.com",
                        "sahan123",
                        Role.MEMBER
                )
        );

        // initialize default books
        saveBook(
                new Book(
                        0,
                        "Java OOP",
                        "Dr.Tharaka Sankalpa",
                        "BOOK",
                        10
                )
        );
        saveBook(
                new Book(
                        0,
                        "C programming",
                        "Mr.Achintha Chamara",
                        "JOURNAL",
                        5
                )
        );

        // initialize default announcements
        addAnnouncement(
                new Announcement(
                        "Welcome",
                        "BookVerse portal is now open."
                )
        );
    }

    public void addUser(User user) {
        users.put(user.getEmail(), user);
    }

    public User getUser(String email) {
        return users.get(email);
    }

    public List<User> getUsers() {
        return new ArrayList<>(users.values());
    }

    public void saveBook(Book book) {
        // check if the book has an id
        if (book.getId() == 0) {
            book.setId(nextBookId++);
        }
        books.put(book.getId(), book);
    }

    public Book getBook(int id) {
        return books.get(id);
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books.values());
    }

    public void removeBook(int id) {
        books.remove(id);
    }

    public void addLoan(Loan loan) {
        loan.setId(nextLoanId++);
        loans.put(loan.getId(), loan);
    }

    public Loan getLoan(int id) {
        return loans.get(id);
    }

    public List<Loan> getLoans() {
        return new ArrayList<>(loans.values());
    }

    public void addAnnouncement(Announcement announcement) {
        announcement.setId(nextAnnouncementId++);
        announcements.put(announcement.getId(), announcement);
    }

    public List<Announcement> getAnnouncements() {
        return new ArrayList<>(announcements.values());
    }

    public void removeAnnouncement(int id) {
        announcements.remove(id);
    }

}
