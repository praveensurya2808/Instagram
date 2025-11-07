package followRequestState;

import dto.FollowRequest;
import interfaces.NotificationService;
import services.NotificationServiceImpl;

public class HoldState extends State{
    public HoldState() {
        super(new NotificationServiceImpl());
    }

    @Override
    public void Notifyuser(FollowRequest followRequest) {
        notificationService.notify("You have got a follow request",followRequest.getReceiver());
    }
}
