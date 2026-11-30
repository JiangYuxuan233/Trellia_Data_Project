package repository;

import model.*;
import java.util.*;
import java.time.*;
public class DestinationRepository {
    private static final Map<Long, Destination> data = new HashMap<>();
    private static long nextId = 1;
    public Optional<Destination> findById(long id) { return Optional.ofNullable(data.get(id)); }
    public List<Destination> findAll() { return new ArrayList<>(data.values()); }
    public Destination findOrCreate(String name, String location) {
        for (Destination d : data.values()) if (d.getName().equalsIgnoreCase(name.trim()) && d.getLocation().equalsIgnoreCase(location.trim())) return d;
        Destination d = new Destination(nextId++, name.trim(), location.trim()); data.put(d.getDestinationId(), d); return d;
    }
    public void markChecked(long id, LocalDateTime time) { findById(id).orElseThrow().setLastChecked(time); }
}

