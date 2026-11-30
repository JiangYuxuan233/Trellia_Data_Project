import model.User;
import model.TravelPlan;
import model.Destination;
import model.DestinationUpdate;
import model.UpdateType;

import java.time.LocalDate;

public class TravelApplication {

    public static void main(String[] args) {

        // 1. Create a user
        User user = new User(1, "Alice");

        // 2. Create a destination
        Destination destination = new Destination(
                201,
                "Taronga Zoo",
                "Sydney, Australia"
        );

        // 3. Create a travel plan
        TravelPlan plan = new TravelPlan(
                101,
                user.getUserId(),
                destination.getDestinationId(),
                LocalDate.of(2026, 12, 5)
        );

        // 4. Create a simulated AI result
        DestinationUpdate update = new DestinationUpdate(
                301,
                destination.getDestinationId(),
                UpdateType.CLOSURE,
                "Temporary Closure",
                "An exhibit will be temporarily closed.",
                LocalDate.of(2026, 12, 5),
                LocalDate.of(2026, 12, 7),
                "https://example.com/announcement"
        );

        // 5. Print results
        System.out.println("User: " + user.getName());

        System.out.println(
                "Destination: " + destination.getName()
        );

        System.out.println(
                "Travel Date: " + plan.getTravelDate()
        );

        System.out.println(
                "Update: " + update.getTitle()
        );

        System.out.println(
                "Start Date: " + update.getStartDate()
        );

        System.out.println(
                "End Date: " + update.getEndDate()
        );

        System.out.println(
                "Source: " + update.getSourceUrl()
        );
    }
}
