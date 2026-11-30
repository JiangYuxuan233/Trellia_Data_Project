package model;

import java.time.LocalDate;

public class TravelPlan {

    // Attributes
    private final long planId;
    private final long userId;
    private long destinationId;
    private LocalDate startDate;
    private LocalDate endDate;

    public TravelPlan(
            long planId,
            long userId,
            long destinationId,
            LocalDate travelDate) {

        this(planId, userId, destinationId, travelDate, travelDate);
    }

    public TravelPlan(long planId, long userId, long destinationId, LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null || endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Invalid travel date range");
        }
        this.planId = planId;
        this.userId = userId;
        this.destinationId = destinationId;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public long getPlanId() {
        return planId;
    }

    public long getUserId() {
        return userId;
    }

    public long getDestinationId() {
        return destinationId;
    }

    public LocalDate getTravelDate() {
        return startDate;
    }

    public LocalDate getStartDate() { return startDate; }

    public LocalDate getEndDate() { return endDate; }

    public void setDestinationId(long destinationId) {
        this.destinationId = destinationId;
    }

    public void setTravelDate(LocalDate travelDate) {
        if (travelDate == null) throw new IllegalArgumentException("Invalid travel date");
        this.startDate = travelDate;
        this.endDate = travelDate;
    }
}
