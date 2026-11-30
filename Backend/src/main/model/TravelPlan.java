package model;

import java.time.LocalDate;

public class TravelPlan {

    // Attributes
    private final long planId;
    private final long userId;
    private long destinationId;
    private LocalDate travelDate;

    public TravelPlan(
            long planId,
            long userId,
            long destinationId,
            LocalDate travelDate) {

        this.planId = planId;
        this.userId = userId;
        this.destinationId = destinationId;
        this.travelDate = travelDate;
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
        return travelDate;
    }

    public void setDestinationId(long destinationId) {
        this.destinationId = destinationId;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }
}

