package lk.dulanjaya.app.core.models;

import java.io.Serializable;
import java.time.LocalDate;

public class Announcement implements Serializable {

    private int id;
    private String title;
    private String message;
    private LocalDate date = LocalDate.now();

    public Announcement() {
    }

    public Announcement(String title, String message) {
        this.title = title;
        this.message = message;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
