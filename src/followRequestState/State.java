package followRequestState;

import dto.FollowRequest;
import interfaces.NotificationService;

public abstract class State {
    protected NotificationService notificationService;

    public State(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public abstract  void Notifyuser(FollowRequest followRequest);

}
