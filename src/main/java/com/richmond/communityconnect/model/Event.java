package com.richmond.communityconnect.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

public class Event extends CommunityItem{
    //adding event-specific fields that are declared in the inherited class
    private String eventLocation;
    private Date eventDate;
    private LocalTime eventStartTime;
    private LocalTime eventEndTime;



    //constructor with inherited fields as argument. Super passes the inherited fields to the parent constructor
    public Event(long id, String title, String description, String eventLocation, Date eventDate, LocalTime eventStartTime, LocalTime evenEndTime) {
        //calling the parent class fields using supe
        super(id, title, description);

        //specific fields
        this.eventLocation = eventLocation;
        this.eventDate = eventDate;
        this.eventStartTime = eventStartTime;
        this.eventEndTime = evenEndTime;
    }

    public String getEventLocation() {
        return eventLocation;
    }
    public Date getEventDate() {
        return eventDate;
    }
    public LocalTime getEventStartTime() {
        return eventStartTime;
    }
    public LocalTime getEventEndTime() {
        return eventEndTime;
    }
}