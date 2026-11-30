package repository;

import model.*;
import java.util.*;
import java.time.*;
public class TravelPlanRepository {
    private static final Map<Long, TravelPlan> data = new HashMap<>();
    private static long nextId = 1;
    public TravelPlan create(long userId, long destinationId, LocalDate date) {
        return create(userId, destinationId, date, date);
    }
    public TravelPlan create(long userId, long destinationId, LocalDate start, LocalDate end) {
        TravelPlan p = new TravelPlan(nextId++, userId, destinationId, start, end); data.put(p.getPlanId(), p); return p;
    }
    public List<TravelPlan> findByUserId(long id) { List<TravelPlan> out = new ArrayList<>(); for (TravelPlan p : data.values()) if (p.getUserId()==id) out.add(p); return out; }
    public List<TravelPlan> findByDestinationId(long id) { List<TravelPlan> out = new ArrayList<>(); for (TravelPlan p : data.values()) if (p.getDestinationId()==id) out.add(p); return out; }
    public List<TravelPlan> findActive(LocalDate today) { List<TravelPlan> out = new ArrayList<>(); for (TravelPlan p : data.values()) if (!p.getEndDate().isBefore(today)) out.add(p); return out; }
    public boolean delete(long planId, long userId) { TravelPlan p = data.get(planId); if (p==null || p.getUserId()!=userId) return false; data.remove(planId); return true; }
}
