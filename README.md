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
3. **Search and analyze information.** The AI model follows predefined request templates to search and analyze destination information from external sources, such as websites and, where available, social media platforms through the Meta API.
4. **Create or update destination records.** The backend checks whether the destination already exists in the destination database. It creates a new record if necessary; otherwise, it updates the existing record. The shared data includes destination information, affected dates, and original sources.
5. **Match updates to travel plans.** Destination information is compared with user travel plans. An update is relevant when it concerns the same destination and its affected dates overlap with the user's travel dates.
6. **Notify affected users.** When relevant information changes, the app notifies the users whose travel plans are affected.

The scheduler will continue to check destinations at a defined frequency while they are linked to active trips. If a destination has no active trips, the app will stop requesting AI updates for it. By deduplicating checks and sharing the results, the proposed design aims to reduce repeated AI calls and token consumption. The actual search frequency, information accuracy, source coverage, and token costs still need to be evaluated during the PoC.

## 3. Current Status of Version 1 (V1)

V1 is an early proof of concept. The frontend, storage, scheduling, and AI search are not yet connected into a complete application.

### Project structure

```text
Trellia_Data_Project/
├── Frontend/                  # Reserved for the future user interface
├── Backend/
│   ├── pom.xml                # Maven configuration and dependencies
│   ├── src/main/
│   │   ├── config/            # AI endpoint and request configuration
│   │   ├── model/             # Users, travel plans, destinations, and updates
│   │   ├── repository/        # In-memory storage and lookup operations
│   │   ├── scheduler/         # Selection of destinations associated with active trips
│   │   ├── service/           # Travel plans, updates, matching, notifications, and AI
│   │   ├── TravelApplication.java  # Sample data demonstration
│   │   └── TravelController.java   # Placeholder for future application endpoints
│   ├── src/resources/         # Configuration and AI prompt files
│   └── test/                  # Connection and workflow checks
└── TravelAPP_WorkFlow.png     # Proposed information update workflow
```

### Implemented so far

- Users and travel plans can be created in memory. A plan has a start and end date, and destinations with the same name and location are reused.
- Destination updates can be stored and compared with previous results. Matching checks the destination and overlapping dates, and the notification prototype prints matching updates to the console while suppressing repeats.
- The scheduler can identify distinct destinations associated with current or future trips. It does not yet run automatically.
- The AI service can send requests and read responses. Its primary purpose at this stage is to verify that the API connection works. The command-line connection test accepts a destination and date range; its results are not yet connected to the destination storage or notification workflow.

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
