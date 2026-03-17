package com.airline.reservation.infrastructure.adapter.out.db;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class OrderJpaEntity {
    @Id
    private String id;
    private String reservationId;
    private Double totalAmount;
    private String status;
    private LocalDateTime createdAt;

    public OrderJpaEntity() {}

    public OrderJpaEntity(String id, String reservationId, Double totalAmount, String status, LocalDateTime createdAt) {
        this.id = id;
        this.reservationId = reservationId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.createdAt = createdAt;
    }
    public String getId() { return id; }
    public String getReservationId() { return reservationId; }
    public Double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
