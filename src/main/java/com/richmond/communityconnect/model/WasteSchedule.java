package com.richmond.communityconnect.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class WasteSchedule extends CommunityItem{
    private LocalDate collectionDate;//garbage collection date


    //constructor with inherited fields as argument. Super passes the inherited fields of the parent class
    public WasteSchedule(long id, String title, String description, LocalDate collectionDate) {
        super(id, title, description);
        this.collectionDate = collectionDate;
    }

    public LocalDate getCollectionDate() {
        return collectionDate;
    }

    /// Returns the waste schedule details in a readable format
    @Override
    public String toString() {
        return "ID: " + getId()
                + "\nTitle: " + getTitle()
                + "\nDescription: " + getDescription()
                + "\nCollection Date: " + collectionDate;
    }
}
