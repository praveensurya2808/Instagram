package dto;

import java.util.HashMap;
import java.util.Map;

public class Searchcatalog {
    private Map<String,Profile> Profiles;
    private static Searchcatalog searchcatalog = null;

    private Searchcatalog(){
        this.Profiles = new HashMap<String,Profile>();
    }

    public static Searchcatalog getInstance(){
        if(searchcatalog == null){
            searchcatalog = new Searchcatalog();
        }
        return searchcatalog;
    }

    public Map<String, Profile> getProfiles() {
        return Profiles;
    }

    public void setProfiles(Map<String, Profile> profiles) {
        Profiles = profiles;
    }

}
