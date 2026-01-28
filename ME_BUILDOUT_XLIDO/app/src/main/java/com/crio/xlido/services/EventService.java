package com.crio.xlido.services;

import com.crio.xlido.repository.EventRepository;
import com.crio.xlido.repository.UserRepository;

public class EventService {
    private EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // Create a new event
    public void createEvent(String title, int organizerId, UserRepository userRepository) {
        String result = eventRepository.createEvent(title, organizerId, userRepository);
        System.out.println(result);
    }
    // Delete an event
    public void deleteEvent(int eventId, int userId, UserRepository userRepository) {
        String result = eventRepository.deleteEvent(eventId, userId, userRepository);
        System.out.println(result);
    }
}
