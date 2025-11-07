package followRequestState;

import dto.FollowRequest;
import dto.Profile;
import dto.Searchcatalog;

public class BlockState{

    public void BlockUserviaFollowreq(FollowRequest followRequest){
        Profile profile = followRequest.getSender();
        Searchcatalog searchcatalog = Searchcatalog.getInstance();
        searchcatalog.getProfiles().remove(profile);
    }

    public void BlockuserFollowingorFollower(Profile profile , Profile blockUser){
        profile.getFollowing().remove(blockUser);
        profile.getFollowers().remove(blockUser);

    }


}
