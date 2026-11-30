package repository;

import model.*;
import java.util.*;
import java.time.*;
public class DestinationUpdateRepository {
    private static final Map<Long, DestinationUpdate> data = new HashMap<>();
    private static long nextId = 1;
    public List<DestinationUpdate> findByDestinationId(long id) { List<DestinationUpdate> out = new ArrayList<>(); for (DestinationUpdate u : data.values()) if (u.getDestinationId()==id) out.add(u); return out; }
    public Optional<DestinationUpdate> findExisting(DestinationUpdate u) {
        for (DestinationUpdate old : data.values()) if (old.getDestinationId()==u.getDestinationId() && Objects.equals(old.getTitle(),u.getTitle()) && Objects.equals(old.getSourceUrl(),u.getSourceUrl())) return Optional.of(old);
        return Optional.empty();
    }
    public DestinationUpdate save(DestinationUpdate u) {
        long id = findExisting(u).map(DestinationUpdate::getUpdateId).orElseGet(() -> nextId++);
        DestinationUpdate saved = new DestinationUpdate(id,u.getDestinationId(),u.getType(),u.getTitle(),u.getDescription(),u.getStartDate(),u.getEndDate(),u.getSourceUrl());
        saved.setLastUpdated(u.getLastUpdated()); data.put(id,saved); return saved;
    }
}
