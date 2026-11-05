package com.richmond.communityconnect.model;

import java.time.LocalDate;

public class Announcement extends CommunityItem {

    //class specific fields
    private LocalDate datePosted; //storing the date the announcement was posted
    private Contact postedBy; //only contact person can post announcement: referencing a contact object


    /// constructor with inherited fields as argument. Super passes the inherited fields to the parent constructor
    public Announcement(long id, String title, String description, LocalDate datePosted, Contact postedBy) {

        super(id, title, description);
        this.datePosted = datePosted;
        this.postedBy = postedBy;
    }

    public LocalDate getDatePosted() {
        return datePosted;
    }

    public Contact getPostedBy() {
        return postedBy;
    }

    /// Returns the announcement details in a readable format
    @Override
    public String toString() {
        return "ID: " + getId() +
                "\nTitle: " + getTitle() +
                "\nDescription: " + getDescription() +
                "\nDate Posted: " + datePosted +
                "\nPosted By: " + postedBy.getContactName();
    }

}
