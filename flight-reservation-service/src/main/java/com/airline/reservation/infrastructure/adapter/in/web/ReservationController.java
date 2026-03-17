package com.airline.reservation.infrastructure.adapter.in.web;

import com.airline.reservation.domain.model.Reservation;
import com.airline.reservation.domain.port.in.CreateReservationUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reservations")
@RequiredArgsConstructor
@Tag(name = "Reservations", description = "API para la gestión de reservas de vuelos")
public class ReservationController {
    // Inyectamos el Caso de Uso (Puerto de Entrada)
    private final CreateReservationUseCase createReservationUseCase;

    @PostMapping
    @Operation(summary = "Crear una nueva reserva", description = "Crea una reserva en estado PENDING y emite un evento a Kafka")
    public ResponseEntity<Reservation> createReservation(@Valid @RequestBody CreateReservationRequest request) {
        Reservation reservation = createReservationUseCase.execute(
                request.getFlightNumber(),
                request.getPassengerName(),
                request.getPassengerEmail()
        );
        return new ResponseEntity<>(reservation, HttpStatus.CREATED);
    }
}
