package model;


import java.time.LocalDate;
import java.time.LocalDateTime;

public class DestinationUpdate {

    // Attributes
    private final long updateId;
    private final long destinationId;

    private model.UpdateType type;
    private String title;
    private String description;

    private LocalDate startDate;
    private LocalDate endDate;

    private String sourceUrl;
    private LocalDateTime lastUpdated;

    // Constructor
    public DestinationUpdate(
            long updateId,
            long destinationId,
            model.UpdateType type,
            String title,
            String description,
            LocalDate startDate,
            LocalDate endDate,
            String sourceUrl) {

        this.updateId = updateId;
        this.destinationId = destinationId;
        this.type = type;
        this.title = title;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.sourceUrl = sourceUrl;
        this.lastUpdated = LocalDateTime.now();
    }

    // Getters
    public long getUpdateId() {
        return updateId;
    }

    public long getDestinationId() {
        return destinationId;
    }

    public model.UpdateType getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    // Setters
    public void setType(model.UpdateType type) {
        this.type = type;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
