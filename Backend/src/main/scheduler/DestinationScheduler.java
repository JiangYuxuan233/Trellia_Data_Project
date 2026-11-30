package scheduler;

import model.TravelPlan;
import repository.TravelPlanRepository;
import java.time.LocalDate;
import java.util.Set;
import java.util.stream.Collectors;

public class DestinationScheduler {
    private final TravelPlanRepository plans = new TravelPlanRepository();

    public Set<Long> activeDestinationIds(LocalDate today) {
        return plans.findActive(today).stream()
                .map(TravelPlan::getDestinationId)
                .collect(Collectors.toSet());
    }
}
