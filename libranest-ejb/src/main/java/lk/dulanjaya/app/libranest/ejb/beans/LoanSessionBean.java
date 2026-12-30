package lk.dulanjaya.app.libranest.ejb.beans;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import lk.dulanjaya.app.core.models.*;
import lk.dulanjaya.app.core.services.LoanSession;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Stateless
public class LoanSessionBean implements LoanSession {
    @EJB
    private LibraryStore libraryStore;


    @Override
    public boolean reserveBook(User user, int bookId) {
        Book book = libraryStore.getBook(bookId);

        // counting the total of the reserved or borrowed loans
        long active = getLoans(user, null).stream()
                .filter(loan ->
                        loan.getStatus() == LoanStatus.RESERVED || loan.getStatus() == LoanStatus.BORROWED
                )
                .count();

        if (user.getRole() != Role.MEMBER || book == null || book.getCopies() < 1 || active >= 3)
            return false;

        // reduce the copies count by 1
        book.setCopies(book.getCopies() - 1);
        libraryStore.addLoan(
                new Loan(
                        bookId,
                        book.getTitle(),
                        user.getEmail()
                )
        );
        return true;
    }

    @Override
    public List<Loan> getLoans(User user, LoanStatus status) {
        return libraryStore.getLoans().stream()
                // get all the loans that belongs to the particular user or Librarian
                .filter(loan ->
                        user.getRole() == Role.LIBRARIAN || loan.getEmail().equals(user.getEmail())
                )
                // filter with the loan status
                .filter(loan ->
                        null == loan.getStatus() || loan.getStatus().equals(status)
                )
                .collect(Collectors.toList());
    }

    @Override
    public void changeStatus(User user, int loanId, LoanStatus status) {
        Loan loan = libraryStore.getLoan(loanId);

        if (null == loan)
            return;

        boolean librarian = user.getRole() == Role.LIBRARIAN;
        boolean reserved = loan.getStatus() == LoanStatus.RESERVED;

        // check the validity to change the status of the loan
        boolean allowed = switch (status) {
            case CANCELED:
                yield reserved && loan.getEmail().equals(user.getEmail());

            case BORROWED, REJECTED:
                yield reserved && librarian;

            case RETURNED:
                yield loan.getStatus() == LoanStatus.BORROWED && librarian;

            default:
                yield false;
        };

        if (!allowed)
            return;

        loan.setStatus(status);

        if (status == LoanStatus.BORROWED) {
            loan.setDueDate(LocalDate.now().plusDays(14));

        } else {
            // release the copy
            Book book = libraryStore.getBook(loan.getBookId());

            if (null != book)
                book.setCopies(book.getCopies() + 1);
        }
    }
}
