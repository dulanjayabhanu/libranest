package lk.dulanjaya.app.web.tags;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DueStatusTag extends SimpleTagSupport {

    private LocalDate date;

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public void doTag() throws JspException, IOException {
        long days = ChronoUnit.DAYS.between(LocalDate.now(), date);

        getJspContext().getOut().print(
                days < 0
                        ? "Overdue"
                        : String.format("%d days left", days)
                );
    }

}
