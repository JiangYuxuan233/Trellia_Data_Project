package service;

import model.*;
import repository.*;
import java.time.*;
import java.util.*;
public class MatchingService {
    private final TravelPlanRepository plans=new TravelPlanRepository();
    public boolean matches(TravelPlan p,DestinationUpdate u) {
        LocalDate today = LocalDate.now();
        LocalDate remainingStart = p.getStartDate().isBefore(today) ? today : p.getStartDate();
        return p.getDestinationId()==u.getDestinationId() && !p.getEndDate().isBefore(today)
                && u.getStartDate()!=null && u.getEndDate()!=null
                && !remainingStart.isAfter(u.getEndDate()) && !p.getEndDate().isBefore(u.getStartDate());
    }
    public List<TravelPlan> findMatches(DestinationUpdate u) {
        List<TravelPlan> out=new ArrayList<>();
        for(TravelPlan p:plans.findByDestinationId(u.getDestinationId())) if(matches(p,u)) out.add(p);
        return out;
    }
}
