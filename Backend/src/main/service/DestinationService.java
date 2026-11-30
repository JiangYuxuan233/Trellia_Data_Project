package service;

import model.*;
import repository.*;
import java.time.*;
import java.util.*;
public class DestinationService {
    private final repository.DestinationRepository destinations=new repository.DestinationRepository();
    private final DestinationUpdateRepository updates=new DestinationUpdateRepository();
    public List<DestinationUpdate> saveSearchResults(long destinationId,List<DestinationUpdate> results) {
        if(destinations.findById(destinationId).isEmpty()) throw new IllegalArgumentException("Unknown destination");
        for(DestinationUpdate u:results) validate(destinationId,u);
        List<DestinationUpdate> changed=new ArrayList<>();
        for(DestinationUpdate u:results) {
            Optional<DestinationUpdate> old=updates.findExisting(u);
            if(old.isPresent() && same(old.get(),u)) continue;
            u.setLastUpdated(LocalDateTime.now());
            changed.add(updates.save(u));
        }
        destinations.markChecked(destinationId,LocalDateTime.now());
        return changed;
    }
    public List<DestinationUpdate> getUpdates(long id) { return updates.findByDestinationId(id); }
    private boolean same(DestinationUpdate a,DestinationUpdate b) {
        return a.getType()==b.getType() && Objects.equals(a.getDescription(),b.getDescription()) && Objects.equals(a.getStartDate(),b.getStartDate()) && Objects.equals(a.getEndDate(),b.getEndDate());
    }
    private void validate(long id,DestinationUpdate u) {
        if(u.getDestinationId()!=id || u.getType()==null || blank(u.getTitle()) || blank(u.getDescription()) || blank(u.getSourceUrl())) throw new IllegalArgumentException("Invalid update");
        if(u.getStartDate()!=null && u.getEndDate()!=null && u.getEndDate().isBefore(u.getStartDate())) throw new IllegalArgumentException("Invalid date range");
    }
    private boolean blank(String s) { return s==null || s.isBlank(); }
}
