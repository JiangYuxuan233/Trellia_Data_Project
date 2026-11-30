# Trellia_Data_Project: Traveling App
## 1. Overview
Travel information is often scattered across official websites and social media platforms such as Instagram and Facebook. Travelers may book a trip before a destination announces a temporary closure, a special event, a promotion, or a change in opening hours. Staying informed can require checking several channels regularly and sorting through updates that may not be relevant to their plans.

This project aims to develop a travel notification app that helps users stay informed about the destinations in their itineraries. The app will track official updates and notify users only when an update is relevant to their planned destinations and travel dates. By filtering out unrelated information, it aims to reduce the time and effort spent monitoring multiple sources.

## 2. Development Approach and Considerations

![Proposed travel information update workflow](TravelAPP_WorkFlow.png)

The first version (V1) is intended as a proof of concept (PoC). Since the core of the app involves collecting and summarizing information from online sources, V1 will use an AI model to assess whether this approach is practical. Two key concerns are the accuracy of the results and the amount of tokens required.

Continuously using an AI model to monitor online information separately for every user could lead to significant token consumption. The proposed solution is to store destination information in a shared database, so that multiple users visiting the same destination can benefit from the same set of updates.

The intended workflow is as follows:

1. **Collect and store travel plans.** Users enter their destinations and travel dates through the frontend. Their individual travel plans are saved in the user database.
2. **Schedule destination checks.** A backend scheduler selects destinations associated with active trips, removes duplicates, and schedules checks. If multiple users are visiting the same destination, the scheduler can arrange a shared check instead of making a separate AI request for each user.
3. **Search and analyze information.** The AI model follows predefined request templates to search and analyze destination information. The current connection test uses web search and page fetching; future work may include the Meta API for social media sources, subject to access and data availability.
4. **Create or update destination records.** The backend checks whether the destination already exists in the destination database. It creates a new record if necessary; otherwise, it updates the existing record. The shared data includes destination information, affected dates, and original sources.
5. **Match updates to travel plans.** Destination information is compared with user travel plans. An update is relevant when it concerns the same destination and its affected dates overlap with the user's travel dates.
6. **Notify affected users.** When relevant information changes, the app notifies the users whose travel plans are affected.

The scheduler will continue to check destinations at a defined frequency while they are linked to active trips. If a destination has no active trips, the app will stop requesting AI updates for it. By deduplicating checks and sharing the results, the proposed design aims to reduce repeated AI calls and token consumption. The actual search frequency, information accuracy, source coverage, and token costs still need to be evaluated later.

User travel plans are associated with individual users, while destination information is intended to be shared across users.Persistent storage has not yet been implemented. In the future, user records are expected to be stored locally on each user's device, while destination information is expected to be stored in a shared database accessible to multiple users.

### Design questions need to solve in the future

- **When to call the model:** Initially, the model can be triggered via a scheduled check mechanism for active destinations. As an optimization, in the future, the system should first use standard code to verify whether a destination exists in the database and whether any changes have occurred at the source. The AI ​​should only be invoked when a destination is first created or when an update is detected at the source.
- **Source reliability:** Outputs should, whenever possible, specify the data source, retrieval time, update type, and relevant dates. Preference should be given to official sources, and all links must be verified. If information is missing or unreliable, it should be labeled as "unknown" rather than interpreted as "no relevant events."
- **Changes and duplicates:** The application must implement rules to identify identical announcements originating from different channels, handle changes to titles or links, and determine which types of modifications warrant a new notification. Furthermore, a process must be established to manage expired or retracted announcements.
- **Date boundaries:** Some announcements lack a clear end date (e.g., "closed until further notice"); the logic for reconciling such cases with user itineraries requires further design.
- **PoC evaluation:** The evaluation should assess how well data sources support the required information, the feasibility of obtaining updates, the reliability of result parsing, and the token consumption and processing time for each check.
- **Operational decisions:** Specifics regarding check frequency, notification delivery mechanisms, and the logic for handling user-initiated itinerary changes or cancellations will need to be defined at a later stage.

## 3. Current Status of Version 1 (V1)

So far, the project has established the basic backend architecture and implemented a basic connection to the AI model. The application is still incomplete. Its features will be developed and refined in future updates, with progress documented in this README.

### Project structure

```text
Trellia_Data_Project/
├── Frontend/                  # Reserved for the future user interface
├── Backend/
│   ├── pom.xml                # Maven configuration and dependencies
│   ├── src/main/
│   │   ├── config/            # AI endpoint and request configuration
│   │   ├── model/             # Define data structures：Users, travel plans, destinations, and updates
│   │   ├── repository/        # Interacting with database：Responsible for reading, adding, modifying, and deleting data
│   │   ├── scheduler/         # Control AI calls：manages when AI requests are made to check for destination updates
│   │   ├── service/           # The core operational logic of the app：Travel plans, updates, matching, notifications, and AI
│   │   ├── TravelApplication.java  # Application entry point
│   │   └── TravelController.java   # Frontend and Backend Communication
│   ├── src/resources/         # Configuration and AI prompt files
│   └── test/                  # Functional test documentation, including various hypothetical parameters
```

### Implemented so far

- Users and travel plans can be created in memory. A plan has a start and end date, and destinations with the same name and location are reused.
- Destination updates can be stored and compared with previous results. Matching checks the destination and overlapping dates, and the notification prototype prints matching updates to the console while suppressing repeats.
- The scheduler can identify distinct destinations associated with current or future trips. It does not yet run automatically.
- The AI service can send requests and read responses. Its primary purpose at this stage is to verify that the API connection works. The request declares web search and page-fetching tools, and the command-line connection test accepts a destination and date range. Source coverage and result accuracy still need evaluation; results are not yet connected to the destination storage or notification workflow.

The repositories currently use in-memory collections, including `HashMap`, because the initial prototype is still simple. Data is lost when the program stops. A future version will consider an SQL database for more capable, persistent storage and for supporting integration with the AI workflow. AI integration does not itself require SQL.

### Not yet implemented

- A frontend and backend API for submitting and viewing plans.
- Persistent storage and automatic scheduled checks.
- Converting AI responses into validated destination updates and connecting them to matching and notifications.
- Meta API integration and delivery of notifications to users.
- Handling updates with unknown affected dates: the current matching logic requires both an update start date and end date.

To run the local workflow checks without calling the AI API, from `Backend` run:

```bash
mvn test-compile exec:java -Dexec.mainClass=WorkflowTest -Dexec.classpathScope=test
```
