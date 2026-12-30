package lk.dulanjaya.app.core.models;

import java.io.Serializable;
import java.time.LocalDate;

public class Loan implements Serializable {

    private int id;
    private int bookId;
    private String title;
    private String email;
    private LoanStatus status = LoanStatus.RESERVED;
    private LocalDate dueDate;

    public Loan() {
    }

    public Loan(int bookId, String title, String email) {
        this.bookId = bookId;
        this.title = title;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public void setStatus(LoanStatus status) {
        this.status = status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
