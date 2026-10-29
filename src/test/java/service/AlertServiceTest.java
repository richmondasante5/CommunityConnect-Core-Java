package service;

import com.richmond.communityconnect.model.Event;
import com.richmond.communityconnect.model.WasteSchedule;
import com.richmond.communityconnect.service.AlertService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

public class AlertServiceTest {

    /// The AlertService object that will be tested
    private AlertService alertServiceTest;


    // Runs before each test and creates a fresh AlertService
    @BeforeEach
    void setUp() {
        alertServiceTest = new AlertService();
    }


    /// Testing an alert for a future event
    @Test
    void futureEventAlertTest() {

        // Arrange - create an event that will happen 5 days from today
        Event event = new Event(
                1,
                "Community Cleanup",
                "Community cleanup event",
                "Bayfront Park",
                LocalDate.now().plusDays(5),
                LocalTime.of(9, 0),
                LocalTime.of(12, 0)
        );

        // Act - generate the alert for the future event
        String alert = alertServiceTest.getEventAlert(event);

        // Assert - verify that the alert shows the correct number of days remaining
        assertTrue(alert.contains("5 remaining"));
    }


    /// Testing an alert for an event happening today
    @Test
    void eventTodayAlertTest() {

        // Arrange - create an event with today's date
        Event event = new Event(
                1,
                "Community Cleanup",
                "Community cleanup event",
                "Bayfront Park",
                LocalDate.now(),
                LocalTime.of(9, 0),
                LocalTime.of(12, 0)
        );

        // Act - generate the alert
        String alert = alertServiceTest.getEventAlert(event);

        // Assert - verify that the alert says the event is happening today
        assertTrue(alert.contains("is happening today"));
    }


    /// Testing an alert for an event that has already passed
    @Test
    void expiredEventAlertTest() {

        // Arrange - create an event that happened yesterday
        Event event = new Event(
                1,
                "Old Community Event",
                "An event that has already passed",
                "Bayfront Park",
                LocalDate.now().minusDays(1),
                LocalTime.of(9, 0),
                LocalTime.of(12, 0)
        );

        // Act - generate the alert
        String alert = alertServiceTest.getEventAlert(event);

        // Assert - verify that the event is reported as expired
        assertTrue(alert.contains("has expired"));
    }


    /// Testing an alert for a future waste collection
    @Test
    void futureWasteCollectionAlertTest() {

        // Arrange - create a waste collection scheduled 3 days from today
        WasteSchedule wasteSchedule = new WasteSchedule(
                1,
                "Recycling Collection",
                "Weekly recycling collection",
                LocalDate.now().plusDays(3)
        );

        // Act - generate the waste collection alert
        String alert = alertServiceTest.wasteCollectionAlert(wasteSchedule);

        // Assert - verify that the correct number of days remaining is shown
        assertTrue(alert.contains("3 days remaining"));
    }


    /// Testing an alert for waste collection happening today
    @Test
    void wasteCollectionTodayAlertTest() {

        // Arrange - create a waste collection scheduled for today
        WasteSchedule wasteSchedule = new WasteSchedule(
                1,
                "Recycling Collection",
                "Weekly recycling collection",
                LocalDate.now()
        );

        // Act - generate the waste collection alert
        String alert = alertServiceTest.wasteCollectionAlert(wasteSchedule);

        // Assert - verify that today's collection reminder is returned
        assertTrue(alert.contains("garbage collection is today"));
    }


    /// Testing a waste collection date that has already passed
    @Test
    void expiredWasteCollectionAlertTest() {

        // Arrange - create a waste collection scheduled for yesterday
        WasteSchedule wasteSchedule = new WasteSchedule(
                1,
                "Old Collection",
                "Past waste collection",
                LocalDate.now().minusDays(1)
        );

        // Act - try to generate an alert for the past collection
        String alert = alertServiceTest.wasteCollectionAlert(wasteSchedule);

        // Assert - past waste collections do not produce an alert
        assertNull(alert);
    }
}