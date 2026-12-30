package lk.dulanjaya.app.web.tags;

import jakarta.servlet.jsp.PageContext;
import jakarta.servlet.jsp.tagext.TagSupport;
import lk.dulanjaya.app.core.models.User;

public class RoleTag extends TagSupport {

    private String name;

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public int doStartTag() {
        // get the logged user from PageContext
        User user = (User) pageContext.getAttribute("user", PageContext.SESSION_SCOPE);

        return null != user && user.getRole().name().equals(name)
                ? EVAL_BODY_INCLUDE
                : SKIP_BODY;
    }

    @Override
    public int doEndTag() {
        return EVAL_PAGE;
    }

}
