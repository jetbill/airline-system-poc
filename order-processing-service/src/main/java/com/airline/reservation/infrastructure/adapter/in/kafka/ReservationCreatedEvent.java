package com.airline.reservation.infrastructure.adapter.in.kafka;

// Este DTO debe coincidir con la estructura de la clase Reservation del primer microservicio
public class ReservationCreatedEvent {
    private String id;
    private String flightNumber;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
}
