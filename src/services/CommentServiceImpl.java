package services;

import dto.Comment;
import dto.Post;
import dto.Profile;
import interfaces.CommentService;

public class CommentServiceImpl implements CommentService {
    @Override
    public void createCommentonPost(String description, Profile CommentedBy, Post post) {
        Comment comment = new Comment(description,CommentedBy);
        post.getComments().add(comment);

    }

    @Override
    public void replyComment(Comment comment, String description, Profile replyBy) {
        Comment reply = new Comment(description,replyBy);
        comment.getComments().add(reply);

    }
}
