package com.richmond.communityconnect.ui;

import com.richmond.communityconnect.model.*;
import com.richmond.communityconnect.repository.JsonCommunityRepository;
import com.richmond.communityconnect.service.AlertService;
import com.richmond.communityconnect.service.CommunityService;
import com.richmond.communityconnect.service.ReportService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class CommunityConsole {

    // Services and repository used by the console application
    private final CommunityService communityService;
    private final AlertService alertService;
    private final JsonCommunityRepository jsonCommunityRepository;
    private final ReportService reportService;
    private final Scanner scanner;

    public CommunityConsole(CommunityService communityService, AlertService alertService, JsonCommunityRepository jsonCommunityRepository, ReportService reportService) {
        this.communityService = communityService;
        this.alertService = alertService;
        this.jsonCommunityRepository = jsonCommunityRepository;
        this.reportService = reportService;
        this.scanner = new Scanner(System.in);
    }

    /// Displaying menu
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
                case 3 -> searchItems();
                case 4 -> editItem();
                case 5 -> removeItem();
                case 6 -> viewAlertsAndReminders();
                case 7 -> generateReport();
                case 8 -> {
                    jsonCommunityRepository.saveCommunityItems(communityService.getCommunityItems());//saves items automatically when user exits the app
                    System.out.println("Exiting the application. Goodbye!");
                    running = false;
                }
            }
        }

    }

    /// Generates a report and allows the user to display or export it: case 7 from main menu
    private void generateReport() {

        // Retrieve all existing community items for the report
        List<CommunityItem> communityItems = communityService.getCommunityItems();

        // Generate the formatted report from the community items
        String report = reportService.generateReport(communityItems);

        System.out.println("\nChoose report option:");
        System.out.println("1. Display report in console");
        System.out.println("2. Export report to text file");

        String reportChoice = scanner.nextLine();

        // Handle the user's selected report option
        switch (reportChoice) {
            case "1" -> System.out.println(report);
            case "2" -> reportService.exportReport(report);
            default -> System.out.println("Invalid report option. Please choose 1 or 2.");
        }

    }

    /// Displays alerts and reminders for events and waste collection schedules: case 6 from main menu
    private void viewAlertsAndReminders() {

        // Retrieve all existing community items
        List<CommunityItem> communityItems = communityService.getCommunityItems();

        boolean alertFound = false;

        // Check each item and generate an alert for date-sensitive categories
        for (CommunityItem item : communityItems) {

            if (item instanceof Event event) {
                System.out.println(alertService.getEventAlert(event));
                alertFound = true;

            } else if (item instanceof WasteSchedule wasteSchedule) {
                String alert = alertService.wasteCollectionAlert(wasteSchedule);

                // Past waste schedules return null, so only display active alerts
                if (alert != null) {
                    System.out.println(alert);
                    alertFound = true;
                }
            }
        }

        // Display a message when there are no current alerts
        if (!alertFound) {
            System.out.println("\nNo alerts or reminders available.");
        }
    }

    /// Removes an existing community item using its ID after user confirmation: case 5 from main menu
    private void removeItem() {

        // Collect the ID of the community item the user wants to remove
        String idInput = readRequiredInput("\nEnter the ID of the item you want to remove: ");

        long itemId;
        try {
            itemId = Long.parseLong(idInput);
        } catch (NumberFormatException e) {
            System.out.println("\nInvalid ID. Please enter a valid number.");
            return;
        }

        // Check that the community item exists before attempting removal
        CommunityItem existingItem = communityService.getCommunityItemById(itemId);

        if (existingItem == null) {
            System.out.println("\nCommunity item not found.");
            return;
        }

        // Confirm the removal before deleting the item
        String confirmation = readRequiredInput("\nAre you sure you want to remove this item? (Y/N): ");

        if (!confirmation.equalsIgnoreCase("Y")) {
            System.out.println("\nRemoval cancelled.");
            return;
        }

        // Remove the selected community item
        communityService.deleteCommunityItemById(itemId);

        System.out.println("\nCommunity item removed successfully.");
    }

    /// Edits the title and description of an existing community item using its ID: case 4 from main menu
    private void editItem() {

        // Collect the ID of the community item the user wants to edit
        String idInput = readRequiredInput("\nEnter the ID of the item you want to edit: ");

        long itemId;
        try {
            itemId = Long.parseLong(idInput);
        } catch (NumberFormatException e) {
            System.out.println("\nInvalid ID. Please enter a valid number.");
            return;
        }

        // Check that the community item exists
        CommunityItem existingItem = communityService.getCommunityItemById(itemId);

        if (existingItem == null) {
            System.out.println("\nCommunity item not found.");
            return;
        }

        // Collect the updated information
        String newTitle = readRequiredInput("Enter the new title: ");
        String newDescription = readRequiredInput("Enter the new description: ");

        //prompt user on changes
        System.out.print("\nDo you want to save changes? Y/N: ");
        String input = scanner.nextLine().trim();

        if (input.equalsIgnoreCase("Y")) {
            // Update the community item
            communityService.editCommunityItemById(itemId, newTitle, newDescription);
            jsonCommunityRepository.saveCommunityItems(communityService.getCommunityItems()); //persist data immediately
            System.out.println("\nCommunity item updated successfully.");
        } else {
            return;
        }

    }

    /// Searching item: case 3 from main menu
    private void searchItems() {

        // Collect and validate the keyword used to search community items
        String keyword = readRequiredInput("\nEnter a keyword to search: ");

        // Search for community items that contain the entered keyword
        List<CommunityItem> searchResults = communityService.searchCommunityItems(keyword);

        // Stop if no matching community items are found
        if (searchResults.isEmpty()) {
            System.out.println("\nNo matching community items found.");
            return;
        }

        // Display all community items that match the search
        for (CommunityItem item : searchResults) {
            System.out.println(item);
        }
    }

    /// adding community item
    private void addCommunityItem() {
        System.out.println("\nChoose an item type: ");
        System.out.println("1. Announcement");
        System.out.println("2. Contact");
        System.out.println("3. Event");
        System.out.println("4. Waste Schedule");

        String itemCategory = scanner.nextLine();

        //verifying selection using switch statement
        switch (itemCategory) {

            ///adding announcement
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
                jsonCommunityRepository.saveCommunityItems(communityService.getCommunityItems()); //persist data immediately

                System.out.println("\nAnnouncement added successfully.");
            }

            ///adding contact item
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

                // Add the contact to the community items list
                communityService.addCommunityItem(contact);
                jsonCommunityRepository.saveCommunityItems(communityService.getCommunityItems()); //persist data immediately

                System.out.println("\nContact added successfully.");
            }

            ///adding event item
            case "3" -> {
                // Generate a unique ID and collect required event details
                long itemId = communityService.generateId();

                String title = readRequiredInput("Enter event title: ");
                String description = readRequiredInput("Enter event description: ");
                String eventLocation = readRequiredInput("Enter event location: ");
                LocalDate eventDate = readValidDate("Enter event date (yyyy-MM-dd): ");
                LocalTime eventStartTime = readValidTime("Enter start time (HH:mm): ");
                LocalTime eventEndTime = readValidTime("Enter end time (HH:mm): ");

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
                jsonCommunityRepository.saveCommunityItems(communityService.getCommunityItems()); //persist data immediately

                System.out.println("\nEvent added successfully.");
            }

            ///adding waste schedule item
            case "4" -> {
                // Generate a unique ID and collect required waste schedule details
                long itemId = communityService.generateId();

                String title = "Waste Collection";
                String description = "Please sort and separate all waste using the appropriate bags or containers and place them " +
                        "by the roadside before 10:00 AM.";

                // Collect and convert the collection date from text to LocalDate
                LocalDate collectionDate = readValidDate("Enter collection date (yyyy-MM-dd): ");

                // Create and add the waste schedule
                WasteSchedule wasteSchedule = new WasteSchedule(itemId, title, description, collectionDate);

                communityService.addCommunityItem(wasteSchedule);
                jsonCommunityRepository.saveCommunityItems(communityService.getCommunityItems()); //persist data immediately

                System.out.println("Waste schedule added successfully.");
            }
            default -> System.out.println("Invalid item type. Please choose an option from 1 to 4.");
        }

    }


    /// View item by category-> case 2 from main menu
    private void viewItemsByCategory() {

        // Display the available community item categories
        System.out.println("\nChoose a category:");

        System.out.println("1. Announcement");
        System.out.println("2. Contact");
        System.out.println("3. Event");
        System.out.println("4. Waste Schedule");

        int categoryChoice = scanner.nextInt();
        scanner.nextLine(); // Clear leftover newline
        String category;

        // Convert the user's menu choice into the category used by the service
        switch (categoryChoice) {
            case 1 -> category = "Announcement";
            case 2 -> category = "Contact";
            case 3 -> category = "Event";
            case 4 -> category = "WasteSchedule";
            default -> {
                System.out.println("Invalid category. Please choose an option from 1 to 4.");
                return;
            }
        }

        // Retrieve all community items belonging to the selected category
        List<CommunityItem> items = communityService.viewItemByCategory(category);

        // Stop if there are no items available in the selected category
        if (items.isEmpty()) {
            System.out.println("\nNo items found in this category.");
            return;
        }

        // Display each item returned by the service
        for (CommunityItem item : items) {
            System.out.println(item);
        }
    }

    /// Reads required text input and keeps prompting until a valid value is entered
    private String readRequiredInput(String prompt) {
        String validatedInput;

        /// Ask at least once and repeat while the user enters an empty value
        do {
            System.out.print(prompt);//showing the prompt to the user
            validatedInput = scanner.nextLine().trim();

            if (validatedInput.isEmpty()) {
                System.out.println("\nThis field is required. Please try again.");
            }

        } while (validatedInput.isEmpty());

        return validatedInput;
    }

    /// Reads a time and keeps prompting until a valid time is entered
    private LocalTime readValidTime(String prompt) {
        while (true) {
            try {
                String input = readRequiredInput(prompt);
                return LocalTime.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("\nInvalid time. Please use the format HH:mm.");
            }
        }
    }

    /// Reads a date and keeps prompting until a valid date is entered
    private LocalDate readValidDate(String prompt) {
        while (true) {//creating a loop that runs until date is returned
            try {
                String input = readRequiredInput(prompt); //readRequiredInput method checks for empty date entry
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("\nInvalid date. Please use the format yyyy-MM-dd.");
            }
        }
    }

}
