import service.AIService;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Scanner;

public class AIConnectionTest {

    public static void main(String[] args) throws Exception {

        AIService aiService = new AIService();

        // 1. Load system prompt
        String systemPrompt = Files.readString(
                Path.of("src/resources/prompts/system_prompts.txt")
        );

        // 2. Read destination and travel period from the user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Destination: ");
        String destination = scanner.nextLine().trim();
        System.out.print("Location (city, country): ");
        String location = scanner.nextLine().trim();
        System.out.print("Start date (YYYY-MM-DD): ");
        LocalDate startDate = LocalDate.parse(scanner.nextLine().trim());
        System.out.print("End date (YYYY-MM-DD): ");
        LocalDate endDate = LocalDate.parse(scanner.nextLine().trim());

        if (destination.isEmpty() || location.isEmpty() || endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Enter a destination and location, and ensure the end date is not before the start date.");
        }

        String userPrompt = """
                Destination: %s
                Location: %s
                Search date: %s
                Relevant period: %s to %s

                Execute the destination information retrieval task.
                """.formatted(destination, location, LocalDate.now(), startDate, endDate);

        // 3. Send API request
        String answer = aiService.chat(systemPrompt, userPrompt);

        // 4. Display AI response
        System.out.println(answer);
    }
}
