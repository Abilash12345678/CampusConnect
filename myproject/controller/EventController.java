package com.myproject.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.myproject.dto.EventDTO;
import com.myproject.model.Event;
import com.myproject.service.EventService;
import com.myproject.util.ResponseUtil;

@RestController
	@RequestMapping("/api/events")
	public class EventController {

	    @Autowired
	    private EventService eventService;

	    @PostMapping("/save")
	    public Map<String, Object> saveEvent(@RequestBody EventDTO eventDTO) {
	        Event event = eventService.saveEvent(eventDTO);
	        return ResponseUtil.frameResponse("Event saved successfully", HttpStatus.CREATED, event);
	    }

	    @GetMapping("/all")
	    public Map<String, Object> getAllEvents() {
	        List<Event> events = eventService.getAllEvents();
	        return ResponseUtil.frameResponse("All events fetched", HttpStatus.OK, events);
	    }

	    @PutMapping("/update/{id}")
	    public Map<String, Object> updateEvent(@PathVariable Long id, @RequestBody EventDTO eventDTO) {
	        Event updated = eventService.updateEvent(id, eventDTO);
	        if (updated != null) {
	            return ResponseUtil.frameResponse("Event updated successfully", HttpStatus.OK, updated);
	        } else {
	            return ResponseUtil.frameResponse("Event not found", HttpStatus.NOT_FOUND);
	        }
	    }

	    @DeleteMapping("/delete/{id}")
	    public Map<String, Object> deleteEvent(@PathVariable Long id) {
	        boolean deleted = eventService.deleteEvent(id);
	        if (deleted) {
	            return ResponseUtil.frameResponse("Event deleted successfully", HttpStatus.OK);
	        } else {
	            return ResponseUtil.frameResponse("Event not found", HttpStatus.NOT_FOUND);
	        }
	    }
	}



