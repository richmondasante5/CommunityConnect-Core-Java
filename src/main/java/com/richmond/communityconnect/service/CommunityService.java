package com.richmond.communityconnect.service;

import com.richmond.communityconnect.model.*;

import java.util.*;

public class CommunityService {
    private List<CommunityItem> communityItems = new ArrayList<>(); // list to hold the community items while the app is running

    public CommunityService(List<CommunityItem> communityItems) {
        this.communityItems = communityItems;
    }

    //the logics for performing various operations of the app: help us add items, view items, sort items, etc

    //adding a community item we receive to the items list
    public void addCommunityItem(CommunityItem communityItem) {
        communityItems.add(communityItem);
    }

    // Returning all community items
    public List<CommunityItem> getCommunityItems() {
        return communityItems;
    }

    ///searching community items
    public List<CommunityItem> searchCommunityItems(String keyword) {
        List<CommunityItem> searchResults = new ArrayList<>(); //only items matching the keyword are displayed

        for (CommunityItem communityItem : communityItems) {

            //checking if the item contains the keyword
            if (communityItem.getTitle().toLowerCase().contains(keyword.toLowerCase()) || communityItem.getDescription().toLowerCase().contains(keyword.toLowerCase())) {
                searchResults.add(communityItem);

                // Add the matching item to the search results
                searchResults.add(communityItem);
            }
        }
        return searchResults;
    }

    //searching a specific communityItem by its ID
    public CommunityItem getCommunityItemById(long id) {

        for (CommunityItem communityItem : communityItems) {
            //if the ID matched any ID in the list, return id
            if (communityItem.getId() == id) {
                return communityItem;
            }
        }
        return null;
    }

    /// removing or deleting community items
    public CommunityItem deleteCommunityItemById(long id) {

        //looping through the list to find the ID; Iterator is the best for looping and deleting at the same time
        Iterator<CommunityItem> iterator = communityItems.iterator();

        while (iterator.hasNext()) {
            CommunityItem communityItem = iterator.next();

            if (communityItem.getId() == id) {
                // remove/delete the current item
                iterator.remove();
                return communityItem;
            }
        }
        return null;
    }

    /// Edit community items
    public CommunityItem editCommunityItemById(long id, String title, String description) {

        //checking if the item ID exist in the list using for loop
        for (CommunityItem communityItem : communityItems) {
            if (communityItem.getId() == id) {

                //edit title and description if ID exist
                communityItem.setTitle(title);
                communityItem.setDescription(description);

                return communityItem;
            }
            return null;
        }
        return null;
    }

    /// viewing item by category
    public List<CommunityItem> viewItemByCategory(String itemCategoryName) {

        List<CommunityItem> communityItemList = new ArrayList<>();//list holding empty list of community items

        //checking community item in community items list
        for (CommunityItem communityItem : communityItems) {

            //check of the item is instance of Community Item and matches the item category arg
            if (communityItem instanceof Event && itemCategoryName.equalsIgnoreCase("Event")) {
                communityItemList.add(communityItem);
            } else if (communityItem instanceof Contact && itemCategoryName.equalsIgnoreCase("Contact")) {
                communityItemList.add(communityItem);
            } else if (communityItem instanceof Announcement && itemCategoryName.equalsIgnoreCase("Announcement")) {
                communityItemList.add(communityItem);
            } else if (communityItem instanceof WasteSchedule && itemCategoryName.equalsIgnoreCase("WasteSchedule")) {
                communityItemList.add(communityItem);
            } else {
                System.out.println("Item cat not found!");
            }

            // Sorts Events by date and other categories alphabetically by title
            if (itemCategoryName.equalsIgnoreCase("Event")) {
                communityItemList.sort(Comparator.comparing((CommunityItem item) -> ((Event) item).getEventDate()));
            } else {
                communityItemList.sort(Comparator.comparing(CommunityItem::getTitle));
            }


            return communityItemList;
        }

        return communityItems;
    }

    /// Generate a unique ID for a new community item
    public long generateId() {
        long highestId = 0;

        for (CommunityItem communityItem : communityItems) {
            long currentId = communityItem.getId();

            if (currentId > highestId) {
                highestId = currentId;
            }
        }

        return highestId + 1;
    }




}
