package com.airline.reservation.application.service;


import com.airline.reservation.domain.model.Order;
import com.airline.reservation.domain.port.in.ProcessOrderUseCase;
import com.airline.reservation.domain.port.out.OrderRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class ProcessOrderService implements ProcessOrderUseCase {
    private static final Logger log = LoggerFactory.getLogger(ProcessOrderService.class);
    private final OrderRepositoryPort orderRepositoryPort;

    // Inyección explícita por constructor (para evitar problemas con el IDE)
    public ProcessOrderService(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    @Transactional
    public Order process(String reservationId) {
        log.info("Procesando orden para la reserva ID: {}", reservationId);

        Order newOrder = Order.create(reservationId);
        Order savedOrder = orderRepositoryPort.save(newOrder);

        log.info("Orden de pago creada exitosamente con ID: {} y estado: {}", savedOrder.getId(), savedOrder.getStatus());
        return savedOrder;
    }
}
