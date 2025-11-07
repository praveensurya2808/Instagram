package interfaces;

import dto.Post;
import dto.Profile;

import java.util.List;

public interface TimelineService {
    List<Post> fetchallPost(Profile profile);
    void addTotimeline(Post post , List<Profile>profiles);

}
