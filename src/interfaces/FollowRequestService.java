package interfaces;

import dto.FollowRequest;
import dto.Post;
import dto.Profile;

import java.util.List;

public interface FollowRequestService {
    void createFollowRequest(Profile sender , Profile receiver);
    List<FollowRequest>fetchAllrequest(Profile profile);
    void rejectFollowRequest(FollowRequest followRequest );
    void acceptFollowRequest(FollowRequest followRequest);
}
