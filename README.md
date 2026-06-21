# Campus Event API 🎯

A REST API built with Spring Boot and MySQL for managing college campus events.

## Tech Stack
- Java
- Spring Boot
- MySQL
- JPA/Hibernate
- REST API

## Features
- Get all events
- Get event by ID
- Add new event
- Update event
- Delete event
- Error handling with proper HTTP status codes

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | /events | Get all events |
| GET | /events/{id} | Get event by ID |
| POST | /events | Add new event |
| PUT | /events/{id} | Update event |
| DELETE | /events/{id} | Delete event |

## Setup
1. Clone the repository
2. Configure MySQL in application.properties
3. Run: ./mvnw spring-boot:run