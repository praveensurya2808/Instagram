package followRequestState;

import dto.FollowRequest;
import interfaces.NotificationService;
import services.NotificationServiceImpl;

public class acceptedState extends State{
    public acceptedState() {
        super(new NotificationServiceImpl());
    }

    @Override
    public void Notifyuser(FollowRequest followRequest) {
        notificationService.notify("Profile following you",followRequest.getReceiver());
    }
}
