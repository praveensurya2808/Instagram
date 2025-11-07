package interfaces;

import dto.Comment;
import dto.Post;
import dto.Profile;

public interface LikeService {
    void likeonPost(Post post , Profile likedBy);
    void unlikeonPost(Post post , Profile unlikedBy);
    void likeComment(Comment comment , Profile likedBy);
    void unlikeComment(Comment comment , Profile unlikedBy);
}
