package com.richmond.communityconnect.service;

import com.richmond.communityconnect.model.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class ReportService {

    /// Exports the generated report to a text file without overwriting an existing report
    public void exportReport(String report) {

        // Get the date the report is generated
        LocalDate generationDate = LocalDate.now();

        // Create the initial report filename using the generation date
        String textReport = "community-report-" + generationDate + ".txt";
        File reportFile = new File(textReport);
        int counter = 1;

        // Generate a numbered filename if a report with the same name already exists
        while (reportFile.exists()) {
            textReport = "community-report-" + generationDate + "-" + counter + ".txt";
            reportFile = new File(textReport);
            counter++;
        }

        // Write the generated report to the new text file
        try (FileWriter writer = new FileWriter(reportFile)) {
            writer.write(report);
            System.out.println("\nReport exported successfully to " + textReport);

        } catch (IOException e) {
            System.out.println("Error exporting report: " + e.getMessage());
        }
    }

    /// Generates a readable report from all community items
    public String generateReport(List<CommunityItem> communityItems) {
        StringBuilder report = new StringBuilder();
        report.append("\n=== COMMUNITY CONNECT REPORT ===\n");

        // Loop through all community items and add each item to the report
        for(CommunityItem communityItem: communityItems){

            // Identify the item type and add its details to the report
            if(communityItem instanceof Announcement announcement){
                report.append("\nAnnouncement\n------------------------\n").append(announcement).append("\n");;
            }else if(communityItem instanceof Contact contact){
                report.append("\nContact\n------------------------\n").append(contact).append("\n");;
            }else if(communityItem instanceof Event event){
                report.append("\nEvent\n------------------------\n").append(event).append("\n");;
            }else if(communityItem instanceof WasteSchedule wasteSchedule){
                report.append("\nWasteSchedule\n------------------------\n").append(wasteSchedule).append("\n");;
            }
        }
        return report.toString();
    }

    

}
