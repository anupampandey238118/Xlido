package com.crio.xlido.entity;

public class Event {
    private int eventId;
    private String title;
    private int organizerId;

    // Constructor
    public Event(String title, int organizerId, int eventId) {
        this.title = title;
        this.organizerId = organizerId;
        this.eventId = eventId;
    }

    // Getters and Setters
    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getOrganizerId() {
        return organizerId;
    }

    public void setOrganizerId(int organizerId) {
        this.organizerId = organizerId;
    }
}
