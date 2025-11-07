package interfaces;

import dto.Profile;

import java.util.List;

public interface SearchService {
    List<Profile> search (String searchKey);
}
