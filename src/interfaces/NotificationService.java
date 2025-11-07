package interfaces;

import dto.Profile;

public interface NotificationService {
    void notify(String description, Profile profile);
}
