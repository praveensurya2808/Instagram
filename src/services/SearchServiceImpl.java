package services;

import dto.Profile;
import dto.Searchcatalog;
import interfaces.SearchService;

import java.util.List;
import java.util.Map;

public class SearchServiceImpl implements SearchService {
    @Override
    public List<Profile> search(String searchKey) {
        Map<String , Profile>searchProfile = Searchcatalog.getInstance().getProfiles();
        return  null;
    }
}
