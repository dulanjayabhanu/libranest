package lk.dulanjaya.app.core.services;

import lk.dulanjaya.app.core.models.User;

import java.util.List;

public interface UserSession {

    User getUserByEmail(String email);
    boolean validationUser(String email, String password);

    boolean registerUser(User user);
    List<User> getMembers();
    void changeMemberStatus(String email);

}
