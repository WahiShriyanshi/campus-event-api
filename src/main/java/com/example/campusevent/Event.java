package com.example.campusevent;

public class Event {
	private int id;
	private String name;
	private String venue;
	private String date;
	private int totalSeats;
	private int availableSeats;

	public Event(int id, String name, String venue, String date, int totalSeats, int availableSeats) {
		this.id = id;
		this.name = name;
		this.venue = venue;
		this.date = date;
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
	}

	public int getId() {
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

	public int getTotalSeats() {
		return totalSeats;
	}

	public int getAvailableSeats() {
		return availableSeats;
	}
}
