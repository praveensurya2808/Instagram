package interfaces;

import dto.Comment;
import dto.Post;
import dto.Profile;

public interface CommentService {
    public void createCommentonPost(String description , Profile CommentedBy , Post post);
    void replyComment(Comment comment , String description ,Profile replyBy);
}
