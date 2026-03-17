package com.airline.reservation.domain.model;


import java.time.LocalDateTime;
import java.util.UUID;
public class Order {
    private String id;
    private String reservationId;
    private Double totalAmount;
    private OrderStatus status;
    private LocalDateTime createdAt;

    // Constructor explícito
    public Order(String id, String reservationId, Double totalAmount, OrderStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.reservationId = reservationId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Getters
    public String getId() { return id; }
    public String getReservationId() { return reservationId; }
    public Double getTotalAmount() { return totalAmount; }
    public OrderStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Factory Method
    public static Order create(String reservationId) {
        // Simulamos que todos los vuelos cuestan 500.0 por ahora
        return new Order(
                UUID.randomUUID().toString(),
                reservationId,
                500.00,
                OrderStatus.PROCESSED, // Lo marcamos como procesado directamente por simplicidad
                LocalDateTime.now()
        );
    }

}
