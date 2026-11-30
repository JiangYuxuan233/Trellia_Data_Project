# Trellia_Data_Project: Traveling App
## 1. Overview
Travel information is often scattered across official websites and social media platforms such as Instagram and Facebook. Travelers may book a trip before a destination announces a temporary closure, a special event, a promotion, or a change in opening hours. Staying informed can require checking several channels regularly and sorting through updates that may not be relevant to their plans.

This project aims to develop a travel notification app that helps users stay informed about the destinations in their itineraries. The app will track official updates and notify users only when an update is relevant to their planned destinations and travel dates. By filtering out unrelated information, it aims to reduce the time and effort spent monitoring multiple sources.

## 2. Development Approach and Considerations
   The first version (V1) is a proof of concept (PoC). Since the app depends on collecting and summarizing information from external sources, V1 will use an AI model to test whether the approach is practical. The main concerns are the accuracy of the information and the cost of model usage.
   Continuously asking an AI model to monitor online content for every user could consume a large number of tokens. To reduce repeated work, the proposed design uses a shared destination database: information about a destination can be collected once and reused for users who plan to visit the same place.
   The intended workflow is:

1. A user enters a destination and travel dates in the app. The backend stores this information as part of the user’s travel plan.

2. A scheduler identifies destinations that need to be checked and removes duplicates. If several users plan to visit the same destination, it can be checked once for all of them.

3. An AI model searches available external sources, such as official websites and social media channels, for relevant destination updates. The app stores the results in the destination database, creating a new destination record when needed.

4. The scheduler checks tracked destinations again at a defined frequency and updates the stored information.

5. When an update matches a user’s destination and travel dates, the app sends a notification to that user.

This approach is intended to reduce token usage by sharing destination information across users and avoiding a separate AI search for every user. The actual search frequency, information accuracy, source coverage, and token costs still need to be evaluated during the PoC.

## 3. Current Status of Version 1 (V1)

Development is still ongoing and not yet complete; only the basic structure has been finished, and many components remain unimplemented.