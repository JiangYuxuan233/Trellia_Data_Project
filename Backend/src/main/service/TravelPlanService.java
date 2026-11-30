package service;

import model.*;
import repository.*;
import java.time.*;
import java.util.*;
public class TravelPlanService {
    private final repository.UserRepository users=new repository.UserRepository();
    private final DestinationRepository destinations=new DestinationRepository();
    private final repository.TravelPlanRepository plans=new repository.TravelPlanRepository();
    public User createUser(String name) { return users.create(required(name)); }
    public TravelPlan createPlan(long userId,String name,String location,LocalDate date) {
        return createPlan(userId, name, location, date, date);
    }
    public TravelPlan createPlan(long userId,String name,String location,LocalDate start,LocalDate end) {
        if(users.findById(userId).isEmpty()) throw new IllegalArgumentException("Unknown user");
        if(start==null || end==null || start.isBefore(LocalDate.now()) || end.isBefore(start)) throw new IllegalArgumentException("Invalid travel date range");
        Destination d=destinations.findOrCreate(required(name),required(location));
        return plans.create(userId,d.getDestinationId(),start,end);
    }
    public List<TravelPlan> getPlans(long userId) { return plans.findByUserId(userId); }
    public boolean cancelPlan(long userId,long planId) { return plans.delete(planId,userId); }
    private String required(String s) { if(s==null || s.isBlank()) throw new IllegalArgumentException("Missing text"); return s.trim(); }
}
