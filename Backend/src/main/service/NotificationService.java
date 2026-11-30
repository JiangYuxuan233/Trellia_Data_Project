package service;

import model.*;
import repository.*;
import java.time.*;
import java.util.*;
public class NotificationService {
    private final NotificationRepository notifications=new NotificationRepository();
    private final MatchingService matching=new MatchingService();
    public void notifyMatches(DestinationUpdate u) {
        for(TravelPlan p:matching.findMatches(u)) notifyPlan(p,u);
    }
    public void notifyPlan(TravelPlan p,DestinationUpdate u) {
        if(matching.matches(p,u) && notifications.recordIfNew(p,u)) {
            System.out.printf("User %d | Visit %s to %s | %s: %s | %s%n",p.getUserId(),p.getStartDate(),p.getEndDate(),u.getType(),u.getTitle(),u.getSourceUrl());
        }
    }
}
