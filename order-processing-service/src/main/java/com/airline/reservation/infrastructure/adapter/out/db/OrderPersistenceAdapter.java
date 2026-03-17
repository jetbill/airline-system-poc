package com.airline.reservation.infrastructure.adapter.out.db;

import com.airline.reservation.domain.model.Order;
import com.airline.reservation.domain.port.out.OrderRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class OrderPersistenceAdapter implements OrderRepositoryPort {

    private final OrderJpaRepository repository;

    public OrderPersistenceAdapter(OrderJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Order save(Order order) {
        OrderJpaEntity entity = new OrderJpaEntity(
                order.getId(),
                order.getReservationId(),
                order.getTotalAmount(),
                order.getStatus().name(),
                order.getCreatedAt()
        );
        repository.save(entity);
        return order;
    }
}
