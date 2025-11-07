package services;

import dto.Post;
import dto.Profile;
import interfaces.NotificationService;
import interfaces.PostService;
import interfaces.TimelineService;

public class PostServiceIMpl implements PostService {
    private TimelineService timelineService = new TimelineServiceImpl();

    @Override
    public void createPost(Profile profile, String description) {
        Post post = new Post(description,profile);
        profile.getPosts().add(post);
        if(!profile.isCelebrity()){
            timelineService.addTotimeline(post,profile.getFollowers());
        }
    }
}
