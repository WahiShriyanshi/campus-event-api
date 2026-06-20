package com.example.campusevent;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

	private List<Event> events = new ArrayList<>();

	public EventController() {
		events.add(new Event(1, "Tech Fest", "DIT Auditorium", "2026-08-15", 200, 45));
		events.add(new Event(2, "Hackathon", "Lab 301", "2026-09-10", 50, 20));
		events.add(new Event(3, "AI Workshop", "Seminar Hall", "2026-09-20", 100, 60));
	}

	@GetMapping
	public List<Event> getAllEvents() {
		return events;
	}

	@GetMapping("/{id}")
	public Event getEventById(@PathVariable int id) {
		for (Event event : events) {
			if (event.getId() == id) {
				return event;
			}
		}
		return null;
	}

	@PostMapping
	public Event addEvent(@RequestBody Event newEvent) {
		events.add(newEvent);
		return newEvent;
	}

	@DeleteMapping("/{id}")
	public String deleteEvent(@PathVariable int id) {
		for (int i = 0; i < events.size(); i++) {
			if (events.get(i).getId() == id) {
				events.remove(i);
				return "Event deleted successfully!";
			}
		}
		return "Event not found!";
	}

	@PutMapping("/{id}")
	public Event updateEvent(@PathVariable int id, @RequestBody Event updatedEvent) {
		for (int i = 0; i < events.size(); i++) {
			if (events.get(i).getId() == id) {
				events.set(i, updatedEvent);
				return updatedEvent;
			}
		}
		return null;
	}

}
