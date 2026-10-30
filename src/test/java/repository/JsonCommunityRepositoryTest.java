package repository;

import com.richmond.communityconnect.model.CommunityItem;
import com.richmond.communityconnect.model.Contact;
import com.richmond.communityconnect.repository.JsonCommunityRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonCommunityRepositoryTest {

    // Separate JSON file used only for testing
    private final String testFilePath = "test-community-data.json";

    // Repository object that will be tested
    private JsonCommunityRepository repositoryTest;


    /// Create a fresh repository before each test
    @BeforeEach
    void setUp() {

        // Use the test JSON file instead of the real community-data.json
        repositoryTest = new JsonCommunityRepository(testFilePath);
    }


    /// Delete the test JSON file after each test
    @AfterEach
    void cleanUp() {

        File testFile = new File(testFilePath);

        // Remove the temporary file if it was created
        if (testFile.exists()) {
            testFile.delete();
        }
    }


    /// Testing saving and loading community items
    @Test
    void saveAndLoadCommunityItemsTest() {

        // Arrange - create a list for community items
        List<CommunityItem> communityItems = new ArrayList<>();

        // Create a sample Contact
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


        // Act - save the community items to the test JSON file
        repositoryTest.saveCommunityItems(communityItems);

        // Load the saved items back from the test JSON file
        List<CommunityItem> loadedItems =
                repositoryTest.loadCommunityItems();


        // Assert - verify that one item was loaded
        assertEquals(1, loadedItems.size());

        // Assert - verify that the loaded item is a Contact
        assertInstanceOf(Contact.class, loadedItems.get(0));

        // Assert - verify that the title was saved and loaded correctly
        assertEquals(
                "Community Centre",
                loadedItems.get(0).getTitle()
        );

        // Assert - verify that the description was saved and loaded correctly
        assertEquals(
                "Main community contact",
                loadedItems.get(0).getDescription()
        );
    }


    /// Testing loading when the JSON file does not exist
    @Test
    void loadCommunityItemsWhenFileDoesNotExistTest() {

        // Arrange - make sure the test file does not exist
        File testFile = new File(testFilePath);

        if (testFile.exists()) {
            testFile.delete();
        }


        // Act - attempt to load without an existing JSON file
        List<CommunityItem> loadedItems =
                repositoryTest.loadCommunityItems();


        // Assert - the repository should return a list instead of null
        assertNotNull(loadedItems);

        // Assert - the returned list should be empty
        assertTrue(loadedItems.isEmpty());
    }


    /// Testing saving and loading an empty community item list
    @Test
    void saveEmptyCommunityItemsTest() {

        // Arrange - create an empty community item list
        List<CommunityItem> communityItems = new ArrayList<>();


        // Act - save the empty list
        repositoryTest.saveCommunityItems(communityItems);

        // Load the saved data
        List<CommunityItem> loadedItems =
                repositoryTest.loadCommunityItems();


        // Assert - loading should still return a list
        assertNotNull(loadedItems);

        // Assert - the loaded list should remain empty
        assertTrue(loadedItems.isEmpty());
    }
}