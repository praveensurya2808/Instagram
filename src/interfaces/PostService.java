package interfaces;

import dto.Post;
import dto.Profile;

public interface PostService {
    void createPost(Profile profile , String description);
}
