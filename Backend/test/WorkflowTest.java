import model.DestinationUpdate;
import model.TravelPlan;
import model.UpdateType;
import model.User;
import scheduler.DestinationScheduler;
import service.DestinationService;
import service.MatchingService;
import service.TravelPlanService;

import java.time.LocalDate;
import java.util.List;

public class WorkflowTest {
    public static void main(String[] args) {
        LocalDate start = LocalDate.now().plusDays(1);
        TravelPlanService plans = new TravelPlanService();
        User first = plans.createUser("First");
        User second = plans.createUser("Second");
        TravelPlan trip = plans.createPlan(first.getUserId(), "Example", "Sydney", start, start.plusDays(2));
        TravelPlan other = plans.createPlan(second.getUserId(), "example", "sydney", start, start);
        check(trip.getDestinationId() == other.getDestinationId(), "destination reuse");
        check(new DestinationScheduler().activeDestinationIds(LocalDate.now()).size() == 1, "scheduled destination deduplication");

        DestinationUpdate update = new DestinationUpdate(0, trip.getDestinationId(), UpdateType.CLOSURE,
                "Closure", "Closed", start.plusDays(2), start.plusDays(3), "https://example.com/closure");
        DestinationService destinations = new DestinationService();
        List<DestinationUpdate> changed = destinations.saveSearchResults(trip.getDestinationId(), List.of(update));
        check(changed.size() == 1, "new update saved");
        check(new MatchingService().findMatches(changed.get(0)).size() == 1, "overlapping dates matched");
        check(destinations.saveSearchResults(trip.getDestinationId(), List.of(update)).isEmpty(), "unchanged update ignored");
        update.setDescription("Closed for maintenance");
        check(destinations.saveSearchResults(trip.getDestinationId(), List.of(update)).size() == 1, "changed update detected");
        System.out.println("Workflow checks passed.");
    }

    private static void check(boolean condition, String description) {
        if (!condition) throw new AssertionError(description);
    }
}
