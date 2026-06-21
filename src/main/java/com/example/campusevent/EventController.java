package com.example.campusevent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
	public ResponseEntity<Event> getEventById(@PathVariable Integer id) {
		return eventRepository.findById(id)
				.map(event -> ResponseEntity.ok(event))
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public Event addEvent(@RequestBody Event newEvent) {
		return eventRepository.save(newEvent);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Event> updateEvent(@PathVariable Integer id, @RequestBody Event updatedEvent) {
		if (eventRepository.existsById(id)) {
			updatedEvent.setId(id);
			return ResponseEntity.ok(eventRepository.save(updatedEvent));
		}
		return ResponseEntity.notFound().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEvent(@PathVariable Integer id) {
		if (eventRepository.existsById(id)) {
			eventRepository.deleteById(id);
			return ResponseEntity.ok("Event deleted successfully!");
		}
		return ResponseEntity.notFound().build();
	}
}
