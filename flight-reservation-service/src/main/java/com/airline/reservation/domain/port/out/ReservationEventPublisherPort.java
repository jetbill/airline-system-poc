package com.airline.reservation.domain.port.out;

import com.airline.reservation.domain.model.Reservation;

public interface ReservationEventPublisherPort {
    void publishReservationCreatedEvent(Reservation reservation);
}
