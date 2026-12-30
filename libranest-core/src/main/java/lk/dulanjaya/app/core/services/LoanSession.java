package lk.dulanjaya.app.core.services;

import lk.dulanjaya.app.core.models.Loan;
import lk.dulanjaya.app.core.models.LoanStatus;
import lk.dulanjaya.app.core.models.User;

import java.util.List;

public interface LoanSession {

    boolean reserveBook(User user, int bookId);
    List<Loan> getLoans(User user, LoanStatus status);
    void changeStatus(User user, int loanId, LoanStatus status);

}
