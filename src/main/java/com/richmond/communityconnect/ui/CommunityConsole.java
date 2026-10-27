package com.richmond.communityconnect.ui;

import com.richmond.communityconnect.model.*;
import com.richmond.communityconnect.repository.JsonCommunityRepository;
import com.richmond.communityconnect.service.AlertService;
import com.richmond.communityconnect.service.CommunityService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class CommunityConsole {

    // Services and repository used by the console application
    private CommunityService communityService;
    private AlertService alertService;
    private JsonCommunityRepository repository;
    private Scanner scanner;

    public CommunityConsole(CommunityService communityService, AlertService alertService, JsonCommunityRepository repository) {
        this.communityService = communityService;
        this.alertService = alertService;
        this.repository = repository;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        // Keep displaying the main menu until the user chooses to exit
        while (running) {
            System.out.println("\n=== COMMUNITY CONNECT ===");
            System.out.println("1. Add Community Item");
            System.out.println("2. View Items by Category");
            System.out.println("3. Search Items");
            System.out.println("4. Edit Item");
            System.out.println("5. Remove Item");
            System.out.println("6. View Alerts & Reminders");
            System.out.println("7. Generate Report");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");
            String input = scanner.nextLine();

            // Validate that the user's input can be converted to a number
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number from 1 to 8.");
                continue;
            }

            // Validate that the number matches an available menu option
            if (choice < 1 || choice > 8) {
                System.out.println("Invalid choice. Please choose an option from 1 to 8.");
                continue;
            }

            // Handle the selected menu option
            switch (choice) {
                case 1 -> addCommunityItem();
                case 2 -> viewItemsByCategory();
                case 3 -> System.out.println("Search Items");
                case 4 -> System.out.println("Edit Item");
                case 5 -> System.out.println("Remove Item");
                case 6 -> System.out.println("View Alerts & Reminders");
                case 7 -> System.out.println("Generate Report");
                case 8 -> running = false;
            }
        }

    }

    ///adding community item
    private void addCommunityItem() {
        System.out.println("Choose an item type: ");
        System.out.println("1. Announcement");
        System.out.println("2. Contact");
        System.out.println("3. Event");
        System.out.println("4. Waste Schedule");

        String itemCategory=scanner.nextLine();

        //verifying selection using switch statement
        switch (itemCategory){

            case "1" -> {
                // Generate a unique ID and collect required announcement details
                long itemId = communityService.generateId();

                String title = readRequiredInput("Enter announcement title: ");
                String description = readRequiredInput("Enter announcement description: ");
                LocalDate datePosted = LocalDate.now();

                // Collect the poster's contact details
                String contactName = readRequiredInput("Enter poster name: ");
                String phoneNumber = readRequiredInput("Enter poster phone number: ");
                String email = readRequiredInput("Enter poster email: ");
                String address = readRequiredInput("Enter poster address: ");

                // Create the poster contact required by the Announcement
                long posterId = communityService.generateId();
                Contact postedBy = new Contact(posterId, "Announcement Poster", "Contact details for announcement poster", contactName, phoneNumber, email, address);

                // Create and add the announcement
                Announcement announcement = new Announcement(itemId, title, description, datePosted, postedBy);

                communityService.addCommunityItem(announcement);

                System.out.println("Announcement added successfully.");
            }

            case "2" -> {
                // Generate a unique ID and collect required contact details
                long itemId = communityService.generateId();

                String title = readRequiredInput("Enter contact title: ");
                String description = readRequiredInput("Enter contact description: ");
                String contactName = readRequiredInput("Enter contact name: ");
                String phoneNumber = readRequiredInput("Enter phone number: ");
                String email = readRequiredInput("Enter email: ");
                String address = readRequiredInput("Enter address: ");

                // Create and add the contact
                Contact contact = new Contact(
                        itemId,
                        title,
                        description,
                        contactName,
                        phoneNumber,
                        email,
                        address
                );

                communityService.addCommunityItem(contact);

                System.out.println("Contact added successfully.");
            }
            case "3" -> {
                // Generate a unique ID and collect required event details
                long itemId = communityService.generateId();

                String title = readRequiredInput("Enter event title: ");
                String description = readRequiredInput("Enter event description: ");
                String eventLocation = readRequiredInput("Enter event location: ");

                LocalDate eventDate = LocalDate.parse(
                        readRequiredInput("Enter event date (yyyy-MM-dd): ")
                );

                LocalTime eventStartTime = LocalTime.parse(
                        readRequiredInput("Enter start time (HH:mm): ")
                );

                LocalTime eventEndTime = LocalTime.parse(
                        readRequiredInput("Enter end time (HH:mm): ")
                );

                // Create and add the event
                Event event = new Event(
                        itemId,
                        title,
                        description,
                        eventLocation,
                        eventDate,
                        eventStartTime,
                        eventEndTime
                );

                communityService.addCommunityItem(event);

                System.out.println("Event added successfully.");
            }
            case "4" -> {
                // Generate a unique ID and collect required waste schedule details
                long itemId = communityService.generateId();

                String title = "Waste Collection";
                String description = "Please sort and separate all waste using the appropriate bags or containers and place them " +
                        "by the roadside before 10:00 AM.";

                // Collect and convert the collection date from text to LocalDate
                LocalDate collectionDate = LocalDate.parse(readRequiredInput("Enter collection date (yyyy-MM-dd): "));

                // Create and add the waste schedule
                WasteSchedule wasteSchedule = new WasteSchedule(itemId, title, description, collectionDate);
                communityService.addCommunityItem(wasteSchedule);

                System.out.println("Waste schedule added successfully.");
            }
            default -> System.out.println("Invalid item type. Please choose an option from 1 to 4.");
        }

    }

    /// Reads required text input and keeps prompting until a valid value is entered
    private String readRequiredInput(String prompt) {
        String validatedInput;

        /// Ask at least once and repeat while the user enters an empty value
        do {
            System.out.print(prompt);
            validatedInput = scanner.nextLine().trim();

            if (validatedInput.isEmpty()) {
                System.out.println("This field is required. Please try again.");
            }

        } while (validatedInput.isEmpty());

        return validatedInput;
    }

    ///View item by category-> case 2 from main menu
    private void viewItemsByCategory() {

        // Display the available community item categories
        System.out.println("\nChoose a category:");
        System.out.println("1. Announcement");
        System.out.println("2. Contact");
        System.out.println("3. Event");
        System.out.println("4. Waste Schedule");

        String categoryChoice = scanner.nextLine();
        String category;

        // Convert the user's menu choice into the category used by the service
        switch (categoryChoice) {
            case "1" -> category = "Announcement";
            case "2" -> category = "Contact";
            case "3" -> category = "Event";
            case "4" -> category = "WasteSchedule";
            default -> {
                System.out.println("Invalid category. Please choose an option from 1 to 4.");
                return;
            }
        }

        // Retrieve all community items belonging to the selected category
        List<CommunityItem> items = communityService.viewItemByCategory(category);

        // Stop if there are no items available in the selected category
        if (items.isEmpty()) {
            System.out.println("No items found in this category.");
            return;
        }

        // Display each item returned by the service
        for (CommunityItem item : items) {
            System.out.println(item);
        }
    }
}
