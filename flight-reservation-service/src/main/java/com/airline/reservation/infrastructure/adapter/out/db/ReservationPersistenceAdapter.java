package com.airline.reservation.infrastructure.adapter.out.db;

import com.airline.reservation.domain.model.Reservation;
import com.airline.reservation.domain.model.ReservationStatus;
import com.airline.reservation.domain.port.out.ReservationRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor

public class ReservationPersistenceAdapter implements ReservationRepositoryPort{
    private final ReservationJpaRepository jpaRepository;

    @Override
    public Reservation save(Reservation reservation) {
        // Mapeo Dominio -> JPA
        ReservationJpaEntity entity = ReservationJpaEntity.builder()
                .id(reservation.getId())
                .flightNumber(reservation.getFlightNumber())
                .passengerName(reservation.getPassengerName())
                .passengerEmail(reservation.getPassengerEmail())
                .status(reservation.getStatus().name())
                .createdAt(reservation.getCreatedAt())
                .build();
        ReservationJpaEntity savedEntity = jpaRepository.save(entity);

        // Retornamos el mismo objeto de dominio (o mapeamos de vuelta si el ID se generara en BD)
        return reservation;
    }
    @Override
    public Optional<Reservation> findById(String id) {
        return jpaRepository.findById(id).map(entity ->
                Reservation.builder()
                        .id(entity.getId())
                        .flightNumber(entity.getFlightNumber())
                        .passengerName(entity.getPassengerName())
                        .passengerEmail(entity.getPassengerEmail())
                        .status(ReservationStatus.valueOf(entity.getStatus()))
                        .createdAt(entity.getCreatedAt())
                        .build()
        );
    }
}
