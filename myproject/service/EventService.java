package com.myproject.service;

import java.util.List;

import com.myproject.dto.EventDTO;
import com.myproject.model.Event;

public interface EventService {
	Event saveEvent(EventDTO eventDTO);
    List<Event> getAllEvents();
    Event updateEvent(Long id, EventDTO eventDTO);
    boolean deleteEvent(Long id);

}
