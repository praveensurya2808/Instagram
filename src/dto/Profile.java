package dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Profile {

    private  String email;
    private String password;
    private String id;
    private List<Post> posts;
    private List<FollowRequest>followRequestList;
    private List<Profile>followers;
    private List<Profile>following;
    private  Timeline timeline;
    private boolean isCelebrity;
    private LocalDateTime lastSeen;

    public Profile(String email, String password, String id) {
        this.email = email;
        this.password = password;
        this.id = id;
        followers = new ArrayList<>();
        following = new ArrayList<>();
        followRequestList = new ArrayList<>();
        isCelebrity = false;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getLastSeen() {
        return lastSeen;
    }

    public void setLastSeen(LocalDateTime lastSeen) {
        this.lastSeen = lastSeen;
    }

    public boolean isCelebrity() {
        return isCelebrity;
    }

    public void setCelebrity(boolean celebrity) {
        isCelebrity = celebrity;
    }

    public Timeline getTimeline() {
        return timeline;
    }

    public void setTimeline(Timeline timeline) {
        this.timeline = timeline;
    }

    public List<Profile> getFollowing() {
        return following;
    }

    public void setFollowing(List<Profile> following) {
        this.following = following;
    }

    public List<Profile> getFollowers() {
        return followers;
    }

    public void setFollowers(List<Profile> followers) {
        this.followers = followers;
    }

    public List<FollowRequest> getFollowRequestList() {
        return followRequestList;
    }

    public void setFollowRequestList(List<FollowRequest> followRequestList) {
        this.followRequestList = followRequestList;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
