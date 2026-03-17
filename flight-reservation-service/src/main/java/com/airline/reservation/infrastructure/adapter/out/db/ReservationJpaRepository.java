package com.airline.reservation.infrastructure.adapter.out.db;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface ReservationJpaRepository extends JpaRepository<ReservationJpaEntity, String> {
}
