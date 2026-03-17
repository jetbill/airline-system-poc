package com.airline.reservation.infrastructure.adapter.in.web;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateReservationRequest {
    @NotBlank(message = "El número de vuelo es obligatorio")
    private String flightNumber;

    @NotBlank(message = "El nombre del pasajero es obligatorio")
    private String passengerName;

    @Email(message = "Debe ser un correo electrónico válido")
    @NotBlank(message = "El email es obligatorio")
    private String passengerEmail;
}
