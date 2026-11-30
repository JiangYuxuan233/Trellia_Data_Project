package service;

import model.*;
import repository.*;
import java.time.*;
import java.util.*;
public class MatchingService {
    private final TravelPlanRepository plans=new TravelPlanRepository();
    public boolean matches(TravelPlan p,DestinationUpdate u) {
        LocalDate d=p.getTravelDate();
        return p.getDestinationId()==u.getDestinationId() && !d.isBefore(LocalDate.now()) && u.getStartDate()!=null && u.getEndDate()!=null && !d.isBefore(u.getStartDate()) && !d.isAfter(u.getEndDate());
    }
    public List<TravelPlan> findMatches(DestinationUpdate u) {
        List<TravelPlan> out=new ArrayList<>();
        for(TravelPlan p:plans.findByDestinationId(u.getDestinationId())) if(matches(p,u)) out.add(p);
        return out;
    }
}
