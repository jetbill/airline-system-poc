package com.airline.reservation.infrastructure.adapter.out.db;

import lombok.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationJpaEntity {
    @Id
    private String id;
    private String flightNumber;
    private String passengerName;
    private String passengerEmail;
    private String status;
    private LocalDateTime createdAt;
}
