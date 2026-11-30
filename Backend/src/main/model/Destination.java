package model;

import java.time.LocalDateTime;

public class Destination {

    private final long destinationId;
    private String name;
    private String location;
    private LocalDateTime lastChecked;

    public Destination(
            long destinationId,
            String name,
            String location) {

        this.destinationId = destinationId;
        this.name = name;
        this.location = location;
        this.lastChecked = null;
    }

    public long getDestinationId() {
        return destinationId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getLastChecked() {
        return lastChecked;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setLastChecked(LocalDateTime lastChecked) {
        this.lastChecked = lastChecked;
    }
}

