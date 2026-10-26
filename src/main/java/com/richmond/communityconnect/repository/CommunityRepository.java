package com.richmond.communityconnect.repository;

import com.richmond.communityconnect.model.CommunityItem;

import java.util.List;

public interface CommunityRepository {

    //method for saving the list of community items
    public void saveCommunityItems(List<CommunityItem> communityItems);//save community items state on app closure
    public List<CommunityItem> loadCommunityItems();// load community items state on app restart
}
