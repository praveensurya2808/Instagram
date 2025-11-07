package dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Post {
    private String caption;
    private  Profile postedBy;
    private List<Comment>comments;
    private List<Like>likes;
    private LocalDateTime createdAt;

    public Post(String caption, Profile postedBy) {
        this.caption = caption;
        this.postedBy = postedBy;
        comments = new ArrayList<>();
        likes = new ArrayList<>();
        createdAt = LocalDateTime.now();
    }

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<Like> getLikes() {
        return likes;
    }

    public void setLikes(List<Like> likes) {
        this.likes = likes;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    public Profile getPostedBy() {
        return postedBy;
    }

    public void setPostedBy(Profile postedBy) {
        this.postedBy = postedBy;
    }
}
