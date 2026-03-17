package com.airline.reservation.domain.model;


import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class Reservation {
    private String id;
    private String flightNumber;
    private String passengerName;
    private String passengerEmail;
    private ReservationStatus status;
    private LocalDateTime createdAt;

    // Lógica de negocio encapsulada
    public void confirm() {
        if (this.status == ReservationStatus.CANCELLED) {
            throw new IllegalStateException("Cannot confirm a cancelled reservation");
        }
        this.status = ReservationStatus.CONFIRMED;
    }

    // Factory method (Patrón de Diseño)
    public static Reservation create(String flightNumber, String passengerName, String passengerEmail) {
        return Reservation.builder()
                .id(UUID.randomUUID().toString())
                .flightNumber(flightNumber)
                .passengerName(passengerName)
                .passengerEmail(passengerEmail)
                .status(ReservationStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
    }
}
