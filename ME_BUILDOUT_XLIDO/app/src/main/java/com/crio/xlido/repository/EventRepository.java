package com.crio.xlido.repository;

import java.util.ArrayList;
import java.util.List;
import com.crio.xlido.entity.Event;

public class EventRepository {
    private List<Event> events = new ArrayList<>();
    // private int eventCount = 0;
    private int eventIdCounter = 1;

    // Method to create a new event
    public String createEvent(String title, int organizerId, UserRepository userRepository) {
        // Check if the user exists in the user repository
        if (!userRepository.doesUserExist(organizerId)) {
            return "ERROR: User with an id " + organizerId + " does not exist";
        }

        Event newEvent = new Event(title, organizerId, eventIdCounter);
        events.add(newEvent);
        eventIdCounter++;

        return "Event ID: " + newEvent.getEventId();
    }

    // delete event 
    public String deleteEvent(int eventId, int userId, UserRepository userRepository) {
        // Check if user exists
        if (!userRepository.doesUserExist(userId)) {
            return "ERROR: User with an id " + userId + " does not exist";
        }

        // Find the event with the given eventId
        Event eventToDelete = null;
        for (Event event : events) {
            if (event.getEventId() == eventId) {
                eventToDelete = event;
                break;
            }
        }

        // If the event is not found
        if (eventToDelete == null) {
            return "ERROR: Event with an id " + eventId + " does not exist";
        }

        // Check if the user is the organizer
        if (eventToDelete.getOrganizerId() != userId) {
            return "ERROR: User with an id " + userId + " is not a organizer of Event with an id " + eventId;
        }

        // Remove the event from the list
        events.remove(eventToDelete);

        return "EVENT_DELETED " + eventId;
    }
    
    public boolean doesEventExist(int eventId) {
        for (Event event : events) {
            if (event.getEventId() == eventId) {
                return true;
            }
        }
        return false;
    }

    public Event getEventById(int eventId) {
        return null;
    }
}
