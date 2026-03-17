package com.airline.reservation.domain.port.out;

import com.airline.reservation.domain.model.Order;

public interface OrderRepositoryPort {
    Order save(Order order);
}
