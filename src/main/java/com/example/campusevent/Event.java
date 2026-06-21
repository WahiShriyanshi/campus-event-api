package com.example.campusevent;

import jakarta.persistence.*;

@Entity
@Table(name = "events")
public class Event {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Integer id;
	private String name;
	private String venue;
	private String date;
	private Integer totalSeats;
	private Integer availableSeats;

	public Event() {

	}

	public Event(Integer id, String name, String venue, String date, Integer totalSeats, Integer availableSeats) {
		this.id = id;
		this.name = name;
		this.venue = venue;
		this.date = date;
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
	}

	public Integer getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getVenue() {
		return venue;
	}

	public String getDate() {
		return date;
	}

	public Integer getTotalSeats() {
		return totalSeats;
	}

	public Integer getAvailableSeats() {
		return availableSeats;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public void setTotalSeats(Integer totalSeats) {
		this.totalSeats = totalSeats;
	}

	public void setAvailableSeats(Integer availableSeats) {
		this.availableSeats = availableSeats;
	}
}
