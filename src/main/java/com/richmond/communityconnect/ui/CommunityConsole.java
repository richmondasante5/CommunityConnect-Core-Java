package com.richmond.communityconnect.ui;

import com.richmond.communityconnect.repository.JsonCommunityRepository;
import com.richmond.communityconnect.service.AlertService;
import com.richmond.communityconnect.service.CommunityService;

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


                case 2 -> System.out.println("View Items by Category");
                case 3 -> System.out.println("Search Items");
                case 4 -> System.out.println("Edit Item");
                case 5 -> System.out.println("Remove Item");
                case 6 -> System.out.println("View Alerts & Reminders");
                case 7 -> System.out.println("Generate Report");
                case 8 -> running = false;
            }
        }

    }

    private void addCommunityItem() {
        System.out.println("Choose an item type: ");
        System.out.println("1. Announcement");
        System.out.println("2. Contact");
        System.out.println("3. Event");
        System.out.println("4. Waste Schedule");

        String itemCategory=scanner.nextLine();

        //verifying selection using switch statement
        switch (itemCategory){
            case "1" -> System.out.println("Announcement");
            case "2" -> System.out.println("Contact");
            case "3" -> System.out.println("Event");
            case "4" -> System.out.println("Waste Schedule");
            default -> System.out.println("Invalid item type. Please choose an option from 1 to 4.");
        }


    }
}
