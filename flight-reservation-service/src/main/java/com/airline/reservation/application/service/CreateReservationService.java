package com.airline.reservation.application.service;

import com.airline.reservation.domain.model.Reservation;
import com.airline.reservation.domain.port.in.CreateReservationUseCase;
import com.airline.reservation.domain.port.out.ReservationEventPublisherPort;
import com.airline.reservation.domain.port.out.ReservationRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Slf4j
@Service
@RequiredArgsConstructor
public class CreateReservationService implements CreateReservationUseCase {
    // Inyectamos las INTERFACES (Puertos de salida), no las implementaciones concretas.
    // Esto es el Principio de Inversión de Dependencias (DIP) de SOLID.
    private final ReservationRepositoryPort reservationRepositoryPort;
    private final ReservationEventPublisherPort eventPublisherPort;

    @Override
    @Transactional
    public Reservation execute(String flightNumber,
                               String passengerName,
                               String passengerEmail) {
        log.info("Iniciando creación de reserva para el vuelo {} - Pasajero: {}",
                flightNumber, passengerName);

        // 1. Creación de la entidad de Dominio (La lógica pura)
        Reservation newReservation = Reservation.create(flightNumber, passengerName, passengerEmail);

        // Aquí podrías agregar validaciones de negocio extra llamando a otros puertos,
        // por ejemplo: flightAvailabilityPort.checkAvailability(flightNumber);

        // 2. Persistencia a través del puerto de salida
        Reservation savedReservation = reservationRepositoryPort.save(newReservation);
        log.info("Reserva guardada en base de datos con ID: {}", savedReservation.getId());
        // 3. Publicación del evento hacia Kafka a través del puerto de salida
        // Idealmente aquí se usaría el Patrón Outbox, pero para mantener el alcance
        // del tutorial publicaremos directamente en el broker.
        eventPublisherPort.publishReservationCreatedEvent(savedReservation);
        log.info("Evento de reserva creada publicado exitosamente.");

        return savedReservation;
    }
}
