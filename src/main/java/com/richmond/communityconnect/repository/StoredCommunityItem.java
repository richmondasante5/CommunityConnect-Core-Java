package com.richmond.communityconnect.repository;

import com.google.gson.JsonElement;

public class StoredCommunityItem {

    // Identifies the original CommunityItem subclass, such as Event or Contact
    private String itemType;

    // Stores the actual item data in JSON format
    private JsonElement data;

    // Creates a stored item containing both its type and JSON data
    public StoredCommunityItem(String itemType, JsonElement data) {
        this.itemType = itemType;
        this.data = data;
    }

    public String getItemType() {
        return itemType;
    }

    public JsonElement getData() {
        return data;
    }

}