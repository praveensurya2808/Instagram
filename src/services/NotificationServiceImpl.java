package services;

import dto.Notification;
import dto.Post;
import dto.Profile;
import interfaces.NotificationService;

public class NotificationServiceImpl implements NotificationService {
    @Override
    public void notify(String description, Profile profile) {
        Notification notification = new Notification(description);
        System.out.println(notification);
    }
}
