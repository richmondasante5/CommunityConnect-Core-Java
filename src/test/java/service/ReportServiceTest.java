package service;

import com.richmond.communityconnect.model.CommunityItem;
import com.richmond.communityconnect.model.Contact;
import com.richmond.communityconnect.service.ReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ReportServiceTest {

    // The ReportService object that will be tested
    private ReportService reportServiceTest;


    // Runs before each test and creates a fresh ReportService
    @BeforeEach
    void setUp() {
        reportServiceTest = new ReportService();
    }


    /// Testing report generation with community items
    @Test
    void generateReportTest() {

        // Arrange - create a list that will contain community items
        List<CommunityItem> communityItems = new ArrayList<>();

        // Create a sample Contact for the report
        Contact contact = new Contact(
                1,
                "Community Centre",
                "Main community contact",
                "Daniel",
                "905-555-0188",
                "daniel@example.com",
                "100 Main Street"
        );

        // Add the Contact to the list
        communityItems.add(contact);


        // Act - generate the report from the community items
        String report = reportServiceTest.generateReport(communityItems);


        // Assert - verify that a report was returned
        assertNotNull(report);

        // Assert - verify that the report contains information
        assertFalse(report.isEmpty());

        // Assert - verify that the Contact title appears in the report
        assertTrue(report.contains("Community Centre"));

        // Assert - verify that the Contact name appears in the report
        assertTrue(report.contains("Daniel"));
    }


    /// Testing report generation with an empty community item list
    @Test
    void generateEmptyReportTest() {

        // Arrange - create an empty list
        List<CommunityItem> communityItems = new ArrayList<>();


        // Act - generate a report using the empty list
        String report = reportServiceTest.generateReport(communityItems);


        // Assert - verify that the method still returns a report
        assertNotNull(report);
    }


    /// Testing that a report can be exported without an error
    @Test
    void exportReportTest() {

        // Arrange - create sample report content
        String report = "Community Connect Test Report";


        // Act and Assert -
        // verify that exportReport runs successfully without throwing an exception
        assertDoesNotThrow(() -> reportServiceTest.exportReport(report));
    }
}