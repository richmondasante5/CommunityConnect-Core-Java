# CommunityConnect

CommunityConnect is a Java console application designed to help residents access and manage important community information in one place.

The application allows users to manage announcements, events, waste collection schedules, and community contacts. It also provides search, alerts and reminders, report generation, and local JSON data persistence.

This project demonstrates core Java programming concepts including Object-Oriented Programming (OOP), SOLID design principles, Java Collections, file handling, JSON persistence, exception handling, input validation, and unit testing.

---

## Features

CommunityConnect provides the following functionality:

### 1. Add Community Item

Users can add different types of community information:

- Announcements
- Events
- Waste collection schedules
- Community contacts

Each item is assigned a unique ID.

### 2. View Items by Category

Users can view community information based on a selected category.

- Events are sorted by date.
- Other categories are sorted alphabetically by title.

### 3. Search Items

Users can search for community items using keywords.

The search:

- Checks titles and descriptions
- Is case-insensitive
- Returns matching community items

### 4. Edit Items

Users can locate an existing item using its ID and update its information.

The application asks for confirmation before saving the changes.

### 5. Remove Items

Users can locate and remove an existing community item.

A confirmation is required before an item is permanently removed.

### 6. Alerts and Reminders

The application provides useful community reminders, including:

- Upcoming event alerts
- Waste collection reminders

Expired waste collection schedules are excluded from current reminders.

### 7. Generate Reports

Users can generate a formatted report containing stored community information.

Reports can be:

- Displayed in the console
- Exported to a `.txt` file

The application generates unique report filenames to prevent existing reports from being overwritten.

### 8. Persistent Storage

CommunityConnect stores community information locally using JSON.

Saved information is loaded when the application starts, allowing data to remain available between application sessions.

---

## Technologies Used

- Java 17
- Maven
- Gson
- JUnit 5
- Java Collections Framework
- Java File I/O
- Java Time API
- JSON

---

## Project Architecture

CommunityConnect separates the major responsibilities of the application into different packages.

```text
com.richmond.communityconnect
│
├── model
│   ├── CommunityItem
│   ├── Announcement
│   ├── Event
│   ├── WasteSchedule
│   └── Contact
│
├── repository
│   ├── CommunityRepository
│   ├── JsonCommunityRepository
│   ├── StoredCommunityItem
│   ├── LocalDateAdapter
│   └── LocalTimeAdapter
│
├── service
│   ├── CommunityService
│   ├── AlertService
│   └── ReportService
│
├── ui
│   └── CommunityConsole
│
└── CommunityConnectApplication
```

### Model Layer

The model layer represents the different types of information managed by CommunityConnect.

`CommunityItem` is an abstract parent class containing properties shared by community items, including:

- ID
- Title
- Description

The following classes extend `CommunityItem`:

- `Announcement`
- `Event`
- `WasteSchedule`
- `Contact`

### Service Layer

The service layer contains the main application logic.

#### CommunityService

`CommunityService` handles operations involving community items, including:

- Adding items
- Searching items
- Finding items by ID
- Editing items
- Removing items
- Filtering items by category
- Sorting items
- Generating unique IDs

#### AlertService

`AlertService` is responsible for generating:

- Event alerts
- Waste collection reminders

#### ReportService

`ReportService` is responsible for:

- Generating formatted reports
- Exporting reports to text files
- Preventing existing reports from being overwritten

### Repository Layer

The repository layer handles data persistence.

`CommunityRepository` defines the operations required to save and load community information.

`JsonCommunityRepository` implements these operations using Gson and a local JSON file.

Custom `LocalDateAdapter` and `LocalTimeAdapter` classes are used to serialize and deserialize Java date and time values when reading and writing JSON.

### User Interface Layer

`CommunityConsole` handles interaction between the user and the application.

Its responsibilities include:

- Displaying menus
- Reading user input
- Validating input
- Calling the appropriate services
- Displaying results and error messages

`CommunityConnectApplication` is the entry point of the application. It creates the required repository and service objects, loads stored community data, and starts the console interface.

---

## Object-Oriented Programming

CommunityConnect demonstrates the main principles of Object-Oriented Programming.

### Abstraction

`CommunityItem` is an abstract class that defines the common characteristics shared by the different types of community information.

It provides a common structure without representing one specific type of community item.

### Inheritance

`Announcement`, `Event`, `WasteSchedule`, and `Contact` inherit common properties and behaviour from `CommunityItem`.

This reduces code duplication because shared properties such as ID, title, and description do not need to be declared separately in every subclass.

### Encapsulation

The application uses private fields to protect object data.

Access to the data is provided through appropriate methods such as getters and setters.

### Polymorphism

Different subclasses of `CommunityItem` can be stored and processed through the common parent type.

For example:

```text
List<CommunityItem>
```

This allows announcements, events, waste schedules, and contacts to exist within the same collection while maintaining their individual characteristics.

---

## SOLID and Design Principles

CommunityConnect separates application responsibilities across different classes and layers to improve maintainability and readability.

### Single Responsibility Principle

Classes have clearly separated responsibilities.

Examples include:

- `CommunityConsole` — handles user interaction
- `CommunityService` — handles community item operations
- `AlertService` — handles alerts and reminders
- `ReportService` — handles report generation and export
- `JsonCommunityRepository` — handles JSON persistence

This prevents one class from being responsible for every part of the application.

### Dependency Inversion and Repository Abstraction

`CommunityRepository` provides an abstraction for persistence operations.

`JsonCommunityRepository` implements that abstraction using JSON storage.

This separates the application's business logic from the specific method used to store information.

### Open/Closed Design

The `CommunityItem` abstraction provides a structure that can be extended with additional community item types without redesigning the existing parent model.

---

## Data Structures

The main collection used by CommunityConnect is:

```text
List<CommunityItem>
```

implemented using:

```text
ArrayList<CommunityItem>
```

### Why ArrayList?

`ArrayList` was selected because the application frequently needs to:

- Store multiple community items
- Add new items
- Iterate through items
- Search items
- Filter items
- Display stored information

Additional lists are also created when building search results and category-filtered results.

### Iterator

An `Iterator` is used when removing an item from the collection.

Using an iterator allows an item to be safely removed while iterating through the list.

### Comparator

`Comparator` is used when sorting community information.

- Events are sorted by date.
- Other categories are sorted alphabetically by title.

---

## Validation and Error Handling

CommunityConnect validates user input to reduce invalid data and prevent unnecessary application crashes.

Validation includes:

- Rejecting empty required input
- Validating menu selections
- Handling invalid numeric IDs
- Validating dates using `LocalDate`
- Validating times using `LocalTime`
- Handling `DateTimeParseException`
- Checking whether an item exists before editing or removing it
- Requesting confirmation before removing an item
- Requesting confirmation before saving edits

For example, a date can follow the required `yyyy-MM-dd` format but still represent an invalid calendar date.

An input such as:

```text
2026-11-31
```

uses the correct format but is not a valid date because November has only 30 days.

CommunityConnect handles invalid date input and prompts the user again instead of allowing the application to terminate unexpectedly.

---

## JSON Data Persistence

CommunityConnect uses Gson to save community information to a local JSON file.

When the application starts, previously stored information is loaded:

```text
JSON File
    ↓
JsonCommunityRepository
    ↓
List<CommunityItem>
    ↓
CommunityService
```

When information is saved:

```text
List<CommunityItem>
    ↓
JsonCommunityRepository
    ↓
Gson
    ↓
JSON File
```

Because the application manages different subclasses of `CommunityItem`, stored information allows the repository to reconstruct the correct type of item when loading data.

Custom Gson adapters are used to handle `LocalDate` and `LocalTime` values.

---

## Alerts and Reminders

CommunityConnect provides alerts based on stored community information.

The alert functionality can identify:

- Upcoming community events
- Upcoming waste collection dates

This allows users to quickly see time-sensitive community information without manually searching through every stored item.

---

## Report Generation

CommunityConnect can generate a formatted report containing stored community information.

Users can choose to:

- Display the report in the console
- Export the report to a text file

Exported reports use the current date as part of the filename.

Example:

```text
community-report-2026-11-01.txt
```

If a report with the same filename already exists, the application generates a unique filename rather than overwriting the existing report.

For example:

```text
community-report-2026-11-01-1.txt
```

---

## Unit Testing

CommunityConnect uses JUnit 5 for automated unit testing.

The current project contains **21 test methods** covering important application functionality.

Test classes include:

```text
JsonCommunityRepositoryTest
AlertServiceTest
CommunityServiceTest
ReportServiceTest
```

The tests cover important areas such as:

- Community item operations
- Searching and filtering
- Alerts and reminders
- JSON persistence
- Report functionality

Tests are located under:

```text
src/test/java
```

### Run Tests with Maven

```text
mvn test
```

Using the included Maven Wrapper on Windows:

```text
mvnw.cmd test
```

On macOS or Linux:

```text
./mvnw test
```

---

## How to Run CommunityConnect

### Requirements

Before running the application, make sure the following are available:

- Java 17 or later
- Maven or the included Maven Wrapper
- An IDE such as IntelliJ IDEA or Eclipse, or a command-line environment

### Running from an IDE

1. Clone or download the project.
2. Open the project as a Maven project.
3. Allow Maven to download the required dependencies.
4. Locate:

```text
src/main/java/com/richmond/communityconnect/CommunityConnectApplication.java
```

5. Run `CommunityConnectApplication`.

---

## Main Menu

When CommunityConnect starts, the application displays its main menu.

```text
=== COMMUNITY CONNECT ===

1. Add Community Item
2. View Items by Category
3. Search Items
4. Edit Item
5. Remove Item
6. View Alerts & Reminders
7. Generate Report
8. Exit
```

The user selects an option by entering the corresponding number and then follows the instructions displayed in the console.

---

## Application Flow

A typical operation follows this structure:

```text
User
  ↓
CommunityConsole
  ↓
Service Layer
  ↓
Model / Repository
  ↓
JSON Storage
```

This separation helps keep user interaction, business logic, application models, and persistence responsibilities organized.

---

## Future Improvements

CommunityConnect could be extended in the future with features such as:

- A graphical or web-based user interface
- Database-backed persistence
- User authentication and authorization
- Additional community information categories
- More advanced alerts and notifications
- Expanded editing of category-specific fields
- Deployment as a web or mobile application

---

## Author

**Richmond Asante**

Individual Project — Obsidi Academy Cohort 11