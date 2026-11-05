package com.richmond.communityconnect.service;

import com.richmond.communityconnect.model.Event;
import com.richmond.communityconnect.model.WasteSchedule;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class AlertService {

    //receiving event as arg and creating alert
    public String getEventAlert(Event event) {

        LocalDate currentDate = LocalDate.now(); //getting the current date
        LocalDate eventDate = event.getEventDate();//event date

        //calculating the days left for the event
        final long daysLeft = ChronoUnit.DAYS.between(currentDate, eventDate);//ChronoUnit returns long

        // Creates an alert based on the days remaining
        if (daysLeft > 0) {
            return ("\n" + event.getTitle() + "\n" + daysLeft + " days remaining!\n" +
                    event.getDescription() + "\n" +
                    "Date: " + event.getEventDate() + "\n" +
                    "Venue: " + event.getEventLocation() + "\n" +
                    "Program starts at " + event.getEventStartTime() + "\n" +
                    "Program ends at " + event.getEventEndTime()
            );
            //display this message on the event day
        } else if (daysLeft == 0) {
            return ("\n" + event.getTitle() + " is happening today\n" +
                    event.getDescription() + "\n" +
                    "Date: " + event.getEventDate() + "\n" +
                    "Venue: " + event.getEventLocation() + "\n" +
                    "Program starts at " + event.getEventStartTime() + "\n" +
                    "Program ends at " + event.getEventEndTime() + "\n"
            );
        } else {
            return ("\n" + event.getTitle() + " has expired!");//for a past event
        }
    }

    //alert for waste collection
    public String wasteCollectionAlert(WasteSchedule wasteSchedule){
        //get the current date and the scheduled date for calculating the days remaining
        LocalDate currentDate = LocalDate.now();
        final long daysLeft = ChronoUnit.DAYS.between(currentDate, wasteSchedule.getCollectionDate());//ChronoUnit returns long

        //displaying days left for garbage collection
        if (daysLeft > 0) {
            return ("\n" + daysLeft + " days remaining for garbage collection");
            //display this message on the collection day
        } else if (daysLeft == 0) {
            return ("\nReminder: garbage collection is today");
        }
        return null;
    }

}
