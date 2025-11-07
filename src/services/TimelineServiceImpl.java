package services;

import dto.Post;
import dto.Profile;
import interfaces.TimelineService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TimelineServiceImpl implements TimelineService {
    @Override
    public List<Post> fetchallPost(Profile profile) {
        List<Post>posts = profile.getTimeline().getPosts();
        List<Post>celebPost = pullPost(profile);
        posts.addAll(celebPost);
        profile.getTimeline().setPosts(new ArrayList<>());
        return null;


    }

    @Override
    public void addTotimeline(Post post, List<Profile> profiles) {
        profiles.stream().parallel().forEach(profile -> profile.getTimeline().getPosts().add(post));
    }

    private List<Post> pullPost(Profile profile){
        List<Post>posts = profile.getTimeline().getPosts();
        List<Profile>following = profile.getFollowing();
        List<Profile>celebs = following.stream().filter(followings-> followings.isCelebrity()).collect(Collectors.toList());
        celebs.stream().forEach(celeb->posts.addAll(celeb.getPosts()));
        return posts;
    }
}
