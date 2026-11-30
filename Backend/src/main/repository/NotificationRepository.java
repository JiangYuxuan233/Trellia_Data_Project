package repository;

import model.*;
import java.util.*;
import java.time.*;
public class NotificationRepository {
    private static final Set<String> sent = new HashSet<>();
    public boolean recordIfNew(TravelPlan p, DestinationUpdate u) { return sent.add(p.getPlanId()+":"+u.getUpdateId()+":"+u.getLastUpdated()); }
}