package service;
import com.richmond.communityconnect.model.CommunityItem;
import com.richmond.communityconnect.model.Contact;
import com.richmond.communityconnect.model.Event;
import com.richmond.communityconnect.service.CommunityService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CommunityServiceTest {

    // The CommunityService object that will be tested
    private CommunityService communityServiceTest;

    // Runs before each test and creates a fresh CommunityService
    // with an empty list so tests do not affect each other
    @BeforeEach
    void setUp() {
        communityServiceTest = new CommunityService(new ArrayList<>());
    }

    /// Testing adding a community item
    @Test
    void addCommunityItemTest() {

        // Arrange - create a sample Contact to add
        Contact contact = new Contact(
                1,
                "Community Centre",
                "",
                "Daniel",
                "905-555-0188",
                "daniel@example.com",
                "100 Main Street"
        );

        // Act - call the method being tested
        communityServiceTest.addCommunityItem(contact);

        // Assert - verify that exactly one item was added
        assertEquals(1, communityServiceTest.getCommunityItems().size());

        // Assert - verify that the added Contact is actually in the list
        assertTrue(communityServiceTest.getCommunityItems().contains(contact));
    }

    /// Testing searching community items
    @Test
    void searchCommunityItemsTest() {

        // Arrange - create two community items with different titles and descriptions
        Contact contact1 = new Contact(
                1,
                "Community Centre",
                "Main community contact",
                "Daniel",
                "905-555-0188",
                "daniel@example.com",
                "100 Main Street"
        );

        Contact contact2 = new Contact(
                2,
                "Library",
                "Public library information",
                "Sarah",
                "905-555-0123",
                "sarah@example.com",
                "50 King Street"
        );

        // Add both contacts to the service
        communityServiceTest.addCommunityItem(contact1);
        communityServiceTest.addCommunityItem(contact2);

        // Act - search using a keyword that should only match contact1
        List<CommunityItem> searchResults =
                communityServiceTest.searchCommunityItems("Community");

        // Assert - verify that only one item matched the search
        assertEquals(1, searchResults.size());

        // Assert - verify that the correct item was returned
        assertTrue(searchResults.contains(contact1));
    }

    /// Testing getting a community item by ID
    @Test
    void getCommunityItemByIdTest() {

        // Arrange - create and add a Contact with a known ID
        Contact contact = new Contact(
                1,
                "Community Centre",
                "Main community contact",
                "Daniel",
                "905-555-0188",
                "daniel@example.com",
                "100 Main Street"
        );

        communityServiceTest.addCommunityItem(contact);

        // Act - search for the community item using its ID
        CommunityItem result = communityServiceTest.getCommunityItemById(1);

        // Assert - verify that the correct community item was returned
        assertEquals(contact, result);
    }


    /// Testing getting a community item with an ID that does not exist
    @Test
    void getCommunityItemByIdNotFoundTest() {

        // Act - search an empty list for an ID that does not exist
        CommunityItem result = communityServiceTest.getCommunityItemById(99);

        // Assert - verify that no community item was found
        assertNull(result);
    }


    /// Testing editing a community item
    @Test
    void editCommunityItemByIdTest() {

        // Arrange - create and add a Contact
        Contact contact = new Contact(
                1,
                "Old Title",
                "Old Description",
                "Daniel",
                "905-555-0188",
                "daniel@example.com",
                "100 Main Street"
        );

        communityServiceTest.addCommunityItem(contact);

        // Act - edit the title and description of the item
        CommunityItem editedItem = communityServiceTest.editCommunityItemById(
                1,
                "New Title",
                "New Description"
        );

        // Assert - verify that the item was found and edited
        assertNotNull(editedItem);

        // Assert - verify that the new title was saved
        assertEquals("New Title", editedItem.getTitle());

        // Assert - verify that the new description was saved
        assertEquals("New Description", editedItem.getDescription());
    }


    /// Testing editing a community item that does not exist
    @Test
    void editCommunityItemByIdNotFoundTest() {

        // Act - try to edit an ID that is not in the list
        CommunityItem result = communityServiceTest.editCommunityItemById(
                99,
                "New Title",
                "New Description"
        );

        // Assert - verify that nothing was edited
        assertNull(result);
    }


    /// Testing deleting a community item
    @Test
    void deleteCommunityItemByIdTest() {

        // Arrange - create and add a Contact
        Contact contact = new Contact(
                1,
                "Community Centre",
                "Main community contact",
                "Daniel",
                "905-555-0188",
                "daniel@example.com",
                "100 Main Street"
        );

        communityServiceTest.addCommunityItem(contact);

        // Act - delete the item using its ID
        communityServiceTest.deleteCommunityItemById(1);

        // Assert - verify that the item was removed from the list
        assertEquals(0, communityServiceTest.getCommunityItems().size());

        // Assert - verify that the deleted Contact is no longer in the list
        assertFalse(communityServiceTest.getCommunityItems().contains(contact));
    }


    /// Testing viewing community items by category
    @Test
    void viewItemByCategoryTest() {

        // Arrange - create different types of community items
        Contact contact = new Contact(
                1,
                "Community Centre",
                "Main community contact",
                "Daniel",
                "905-555-0188",
                "daniel@example.com",
                "100 Main Street"
        );

        Event event = new Event(
                2,
                "Community Cleanup",
                "Neighbourhood cleanup event",
                "Bayfront Park",
                LocalDate.of(2026, 11, 7),
                LocalTime.of(9, 0),
                LocalTime.of(12, 0)
        );

        // Add both types to the service
        communityServiceTest.addCommunityItem(contact);
        communityServiceTest.addCommunityItem(event);

        // Act - request only Contact items
        List<CommunityItem> results =
                communityServiceTest.viewItemByCategory("Contact");

        // Assert - verify that only one Contact was returned
        assertEquals(1, results.size());

        // Assert - verify that the returned item is the Contact
        assertTrue(results.contains(contact));

        // Assert - verify that the Event was not returned
        assertFalse(results.contains(event));
    }


    /// Testing ID generation
    @Test
    void generateIdTest() {

        // Arrange - create and add an item with ID 1
        Contact contact = new Contact(
                1,
                "Community Centre",
                "Main community contact",
                "Daniel",
                "905-555-0188",
                "daniel@example.com",
                "100 Main Street"
        );

        communityServiceTest.addCommunityItem(contact);

        // Act - generate the next available ID
        long generatedId = communityServiceTest.generateId();

        // Assert - the next generated ID should be 2
        assertEquals(2, generatedId);
    }

}
