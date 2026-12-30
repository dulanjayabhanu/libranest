package lk.dulanjaya.app.bookverse.ejb.beans;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import lk.dulanjaya.app.core.models.Announcement;
import lk.dulanjaya.app.core.services.AnnouncementSession;

import java.util.List;

@Stateless
public class AnnouncementSessionBean implements AnnouncementSession {

    @EJB
    private LibraryStore libraryStore;


    @Override
    public List<Announcement> getAnnouncements() {
        return libraryStore.getAnnouncements();
    }

    @Override
    public void addAnnouncement(Announcement announcement) {
        libraryStore.addAnnouncement(announcement);
    }

    @Override
    public void removeAnnouncement(int id) {
        libraryStore.removeAnnouncement(id);
    }
}
