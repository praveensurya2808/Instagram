package followRequestState;

import dto.FollowRequest;
import interfaces.NotificationService;
import services.NotificationServiceImpl;

public class CancelState extends State{
    public CancelState() {
        super(new NotificationServiceImpl());
    }

    @Override
    public void Notifyuser(FollowRequest followRequest) {
        notificationService.notify("Not accepted the request",followRequest.getReceiver());

    }
}
