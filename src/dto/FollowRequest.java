package dto;

import followRequestState.HoldState;
import followRequestState.State;

public class FollowRequest {
    private Profile sender;
    private Profile receiver;
    private State followRequestState;

    public FollowRequest(Profile receiver, Profile sender) {
        this.receiver = receiver;
        this.followRequestState = new HoldState();
        this.sender = sender;


    }

    public Profile getSender() {
        return sender;
    }

    public Profile getReceiver() {
        return receiver;
    }

    public State getFollowRequestState() {
        return followRequestState;
    }

    public void setFollowRequestState(State followRequestState) {
        this.followRequestState = followRequestState;
    }

    public void SendNotification(){
        followRequestState.Notifyuser(this);
    }
}
