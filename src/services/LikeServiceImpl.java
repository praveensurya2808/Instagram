package services;

import dto.Comment;
import dto.Like;
import dto.Post;
import dto.Profile;
import interfaces.LikeService;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class LikeServiceImpl implements LikeService {
    ReentrantLock lock = new ReentrantLock();
    @Override
    public void likeonPost(Post post, Profile likedBy) {
        if(!checkifPresent(post,likedBy)){
            lock.lock();
            if(!checkifPresent(post,likedBy)){
                Like like = new Like(likedBy);
                post.getLikes().add(like);
            }
            lock.unlock();
        }

    }

    @Override
    public void unlikeonPost(Post post, Profile unlikedBy) {
        if(!checkifPresent(post,unlikedBy)){
            lock.lock();
            if(!checkifPresent(post,unlikedBy)){
                Like like = new Like(unlikedBy);
                post.getLikes().remove(like);
            }
            lock.unlock();
        }

    }

    @Override
    public void likeComment(Comment comment, Profile likedBy) {
        if(!checkifPresentforComments(comment,likedBy)){
            lock.lock();
            if(!checkifPresentforComments(comment ,likedBy )){
                Like like = new Like(likedBy);
                comment.getLikes().add(like);
            }
            lock.unlock();
        }

    }

    @Override
    public void unlikeComment(Comment comment, Profile unlikedBy) {
        if(!checkifPresentforComments(comment,unlikedBy)){
            lock.lock();
            if(!checkifPresentforComments(comment,unlikedBy)){
                Like like = new Like(unlikedBy);
                comment.getLikes().remove(like);
            }
            lock.unlock();
        }

    }

    private boolean checkifPresent(Post post ,Profile likedBy){
        List<Like> likes = post.getLikes();
        return likes.stream().filter(like -> like.getProfile().equals(likedBy)).findFirst().isPresent();
    }

    private boolean checkifPresentforComments(Comment comment ,Profile likedBy){
        List<Like>likes = comment.getLikes();
        return likes.stream().filter(like -> like.getProfile().equals(likedBy)).findFirst().isPresent();
    }
}
