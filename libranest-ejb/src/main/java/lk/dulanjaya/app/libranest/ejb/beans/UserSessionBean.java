package lk.dulanjaya.app.libranest.ejb.beans;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import lk.dulanjaya.app.core.models.Role;
import lk.dulanjaya.app.core.models.User;
import lk.dulanjaya.app.core.services.UserSession;

import java.util.List;
import java.util.stream.Collectors;

@Stateless
public class UserSessionBean implements UserSession {
    @EJB
    private LibraryStore libraryStore;

    @Override
    public User getUserByEmail(String email) {
        return libraryStore.getUser(email);
    }

    @Override
    public boolean validationUser(String email, String password) {
        User user = getUserByEmail(email);

        if (null == user || !user.isActive())
            return false;

        return password.equals(user.getPassword());
    }

    @Override
    public boolean registerUser(User user) {
        // check if the email already exists
        if (null !=getUserByEmail(user.getEmail()))
            return false;

        libraryStore.addUser(user);
        return true;
    }

    @Override
    public List<User> getMembers() {
        return libraryStore.getUsers().stream()
                .filter(user ->
                        Role.MEMBER == user.getRole()
                )
                .collect(Collectors.toList());
    }

    @Override
    public void changeMemberStatus(String email) {
        User user = getUserByEmail(email);

        // make user that user must be a member
        if (null != user && Role.MEMBER == user.getRole())
            user.setActive(!user.isActive());
    }
}
