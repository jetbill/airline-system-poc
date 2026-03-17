package com.airline.reservation.domain.port.in;

import com.airline.reservation.domain.model.Reservation;

public interface CreateReservationUseCase {
    Reservation execute(String flightNumber, String passengerName, String passengerEmail);
}
