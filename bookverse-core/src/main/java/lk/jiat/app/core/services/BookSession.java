package lk.jiat.app.core.services;

import lk.jiat.app.core.models.Book;

import java.util.List;

public interface BookSession {

    List<Book> searchBooks(String keyword, String[] types);
    Book getBook(int id);
    void saveBook(Book book);
    void removeBook(int id);

}
