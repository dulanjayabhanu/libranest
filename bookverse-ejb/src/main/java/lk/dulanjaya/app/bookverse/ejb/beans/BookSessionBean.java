package lk.dulanjaya.app.bookverse.ejb.beans;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import lk.dulanjaya.app.core.models.Book;
import lk.dulanjaya.app.core.services.BookSession;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Stateless
public class BookSessionBean implements BookSession {

    @EJB
    private LibraryStore libraryStore;


    @Override
    public List<Book> searchBooks(String keyword, String[] types) {
        String text = null == keyword
                ? ""
                : keyword.trim().toLowerCase();

        return libraryStore.getBooks().stream()
                // get the only books that containing search keyword
                .filter(book ->
                        book.getTitle().toLowerCase().contains(text)
                )
                // if the search params include types, further filtering is performed
                .filter(book ->
                        null == types || Arrays.asList(types).contains(book.getType())
                )
                .collect(Collectors.toList());
    }

    @Override
    public Book getBook(int id) {
        return libraryStore.getBook(id);
    }

    @Override
    public void saveBook(Book book) {
        libraryStore.saveBook(book);
    }

    @Override
    public void removeBook(int id) {
        libraryStore.removeBook(id);
    }
}
