package com.campus;

public class Event {

    private int eventId;
    private String eventName;
    private double registrationFee;

    public Event(int eventId, String eventName, double registrationFee) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.registrationFee = registrationFee;
    }

    public int getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public double getRegistrationFee() {
        return registrationFee;
    }
}
