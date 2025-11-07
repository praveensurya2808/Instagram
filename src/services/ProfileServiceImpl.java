package services;

import dto.Profile;
import dto.Searchcatalog;
import interfaces.NotificationService;
import interfaces.ProfileService;

public class ProfileServiceImpl implements ProfileService {

    @Override
    public void createProfile(String email, String Password, String id) {
        Profile profile = new Profile(email,Password,id);
        Searchcatalog searchcatalog = Searchcatalog.getInstance();
        searchcatalog.getProfiles().put(id,profile);
    }
}
