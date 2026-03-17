package com.airline.reservation.domain.port.out;

import com.airline.reservation.domain.model.Reservation;

import java.util.Optional;

public interface ReservationRepositoryPort {
    Reservation save(Reservation reservation);
    Optional<Reservation> findById(String id);

}
