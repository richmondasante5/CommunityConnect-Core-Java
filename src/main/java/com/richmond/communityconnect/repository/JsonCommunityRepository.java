package com.richmond.communityconnect.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.richmond.communityconnect.model.*;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileReader;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;

public class JsonCommunityRepository implements CommunityRepository {

    //custom date and time for serialization and deserialization
    private Gson communityGsonData = new GsonBuilder().registerTypeAdapter(LocalDate.class, new LocalDateAdapter()).
            registerTypeAdapter(LocalTime.class, new LocalTimeAdapter()).create(); // Gson object for converting Java objects to and from JSON
    private String filePath; //variable for storing the name of the JSON file

    /// Default constructor used by the actual application
    public JsonCommunityRepository() {
        this.filePath = "community-data.json";
    }

    /// Constructor for unit testing
    public JsonCommunityRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void saveCommunityItems(List<CommunityItem> communityItems) {

        List<StoredCommunityItem> storedCommunityItems = new ArrayList<>();

        // loop through each community item
        for (CommunityItem communityItem : communityItems) {

            //converting the current community item java object into JSON data and store it
            JsonElement itemData = communityGsonData.toJsonTree(communityItem); //itemData holds the converted item

            if (communityItem instanceof Announcement) {
                storedCommunityItems.add(new StoredCommunityItem("Announcement", itemData));
            } else if (communityItem instanceof Contact) {
                storedCommunityItems.add(new StoredCommunityItem("Contact", itemData));
            } else if (communityItem instanceof Event) {
                storedCommunityItems.add(new StoredCommunityItem("Event", itemData));
            } else if (communityItem instanceof WasteSchedule) {
                storedCommunityItems.add(new StoredCommunityItem("WasteSchedule", itemData));
            }
        }

        // Convert the wrapped community items into JSON for saving
        String jsonCommunityItems = communityGsonData.toJson(storedCommunityItems);

        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(jsonCommunityItems);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    @Override
    public List<CommunityItem> loadCommunityItems() {

        List<CommunityItem> communityItems = new ArrayList<>();//create empty community item list

        //Reading file when the app is restarted
        try (FileReader reader = new FileReader(filePath)) {

            // Read the saved JSON as a list of stored community items
            Type storedItemListType = new TypeToken<List<StoredCommunityItem>>() {
            }.getType();

            List<StoredCommunityItem> storedCommunityItems = communityGsonData.fromJson(reader, storedItemListType);
            if (storedCommunityItems == null) {
                return communityItems;
            }

            // Reconstruct each stored item into its original CommunityItem subclass
            for (StoredCommunityItem storedItem : storedCommunityItems) {

                switch (storedItem.getItemType()) {
                    case "Announcement" -> {
                        Announcement announcement = communityGsonData.fromJson(storedItem.getData(), Announcement.class);
                        communityItems.add(announcement);
                    }

                    case "Contact" -> {
                        Contact contact = communityGsonData.fromJson(storedItem.getData(), Contact.class);
                        communityItems.add(contact);
                    }

                    case "Event" -> {
                        Event event = communityGsonData.fromJson(storedItem.getData(), Event.class);
                        communityItems.add(event);
                    }

                    case "WasteSchedule" -> {
                        WasteSchedule wasteSchedule = communityGsonData.fromJson(storedItem.getData(), WasteSchedule.class);
                        communityItems.add(wasteSchedule);
                    }
                }
            }

        } catch (FileNotFoundException e) {

            // Return an empty list when no saved data exists yet
            return new ArrayList<>();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return communityItems;
    }


}