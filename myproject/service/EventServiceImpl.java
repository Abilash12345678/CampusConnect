package com.myproject.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myproject.dto.EventDTO;
import com.myproject.model.Event;
import com.myproject.repository.EventRepository;

@Service
	public class EventServiceImpl implements EventService {

	    @Autowired
	    private EventRepository eventRepository;

	    @Override
	    public Event saveEvent(EventDTO eventDTO) {
	        Event event = new Event();
	        event.setTitle(eventDTO.getTitle());
	        event.setDescription(eventDTO.getDescription());
	        event.setDate(eventDTO.getDate());
	        event.setCreatedBy(eventDTO.getCreatedBy());
	        return eventRepository.save(event);
	    }

	    @Override
	    public List<Event> getAllEvents() {
	        return eventRepository.findAll();
	    }

	    @Override
	    public Event updateEvent(Long id, EventDTO eventDTO) {
	        Optional<Event> optionalEvent = eventRepository.findById(id);
	        if (optionalEvent.isPresent()) {
	            Event event = optionalEvent.get();
	            event.setTitle(eventDTO.getTitle());
	            event.setDescription(eventDTO.getDescription());
	            event.setDate(eventDTO.getDate());
	            event.setCreatedBy(eventDTO.getCreatedBy());
	            return eventRepository.save(event);
	        } else {
	            return null;
	        }
	    }

	    @Override
	    public boolean deleteEvent(Long id) {
	        Optional<Event> optionalEvent = eventRepository.findById(id);
	        if (optionalEvent.isPresent()) {
	            eventRepository.deleteById(id);
	            return true;
	        }
	        return false;
	    }
	}

