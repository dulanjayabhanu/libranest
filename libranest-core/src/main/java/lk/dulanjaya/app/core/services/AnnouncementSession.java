package lk.dulanjaya.app.core.services;

import lk.dulanjaya.app.core.models.Announcement;

import java.util.List;

public interface AnnouncementSession {

    List<Announcement> getAnnouncements();
    void addAnnouncement(Announcement announcement);
    void removeAnnouncement(int id);

}
