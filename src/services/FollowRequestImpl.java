package services;

import dto.FollowRequest;
import dto.Profile;
import followRequestState.CancelState;
import followRequestState.HoldState;
import followRequestState.State;
import followRequestState.acceptedState;
import interfaces.FollowRequestService;

import java.util.List;

public class FollowRequestImpl implements FollowRequestService {
    private State hold = new HoldState();
    private State accept = new acceptedState();
    private State reject = new CancelState();
    @Override
    public void createFollowRequest(Profile sender, Profile receiver) {
        if(checkIfpresent(sender,receiver)){
            throw new RuntimeException("Follow Req already present");
        }
        FollowRequest followRequest = new FollowRequest(sender,receiver);
        receiver.getFollowRequestList().add(followRequest);
        followRequest.SendNotification();
    }

    @Override
    public List<FollowRequest> fetchAllrequest(Profile profile) {
        return profile.getFollowRequestList();
    }

    @Override
    public void rejectFollowRequest(FollowRequest followRequest) {
        followRequest.setFollowRequestState(new CancelState());
        followRequest.SendNotification();
        removeFollowrequest(followRequest);


    }

    @Override
    public void acceptFollowRequest(FollowRequest followRequest) {
        followRequest.setFollowRequestState(new acceptedState());
        followRequest.SendNotification();
        removeFollowrequest(followRequest);
        followRequest.getReceiver().getFollowers().add(followRequest.getSender());

    }
    private boolean checkIfpresent(Profile sender , Profile receiver){
        List<FollowRequest>followRequests = receiver.getFollowRequestList();
        return followRequests.stream().parallel().filter(followRequest -> followRequest.getSender().equals(sender)).findFirst().isPresent();
    }

    private void removeFollowrequest(FollowRequest followRequest){
        followRequest.getReceiver().getFollowRequestList().remove(followRequest);
    }
}
