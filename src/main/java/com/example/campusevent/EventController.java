package com.example.campusevent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

	@Autowired
	private EventRepository eventRepository;

	@GetMapping
	public List<Event> getAllEvents() {
		return eventRepository.findAll();
	}

	@GetMapping("/{id}")
	public Event getEventById(@PathVariable int id) {
		return eventRepository.findById(id).orElse(null);
	}

	@PostMapping
	public Event addEvent(@RequestBody Event newEvent) {
		return eventRepository.save(newEvent);
	}

	@PutMapping("/{id}")
	public Event updateEvent(@PathVariable int id, @RequestBody Event updatedEvent) {
		updatedEvent.setId(id);
		return eventRepository.save(updatedEvent);
	}

	@DeleteMapping("/{id}")
	public String deleteEvent(@PathVariable int id) {
		eventRepository.deleteById(id);
		return "Event deleted successfully!";
	}
}
