package com.airline.reservation.domain.port.in;

import com.airline.reservation.domain.model.Order;

public interface ProcessOrderUseCase {
    Order process(String reservationId);
}
