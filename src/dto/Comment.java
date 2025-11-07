package dto;

import java.util.ArrayList;
import java.util.List;

public class Comment {
    private String description ;
    private Profile addedBy;
    private List<Like>likes;
    private List<Comment>comments;

    public Comment(String description, Profile addedBy) {
        this.description = description;
        this.addedBy = addedBy;
        comments = new ArrayList<>();
        likes = new ArrayList<>();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Profile getAddedBy() {
        return addedBy;
    }

    public void setAddedBy(Profile addedBy) {
        this.addedBy = addedBy;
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
}
