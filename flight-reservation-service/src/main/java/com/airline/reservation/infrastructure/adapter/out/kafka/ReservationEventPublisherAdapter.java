package com.airline.reservation.infrastructure.adapter.out.kafka;

import com.airline.reservation.domain.model.Reservation;
import com.airline.reservation.domain.port.out.ReservationEventPublisherPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ReservationEventPublisherAdapter implements ReservationEventPublisherPort{
    private final StreamBridge streamBridge;
    public ReservationEventPublisherAdapter(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }
    @Override
    public void publishReservationCreatedEvent(Reservation reservation) {
        // En un caso real, mapearías 'Reservation' a un 'ReservationCreatedEventDTO'
        // El nombre "reservationEvents-out-0" debe coincidir EXACTAMENTE con el application.yml
        streamBridge.send("reservationEvents-out-0", reservation);
        log.info("Mensaje enviado a Kafka para la reserva ID: {}", reservation.getId());
      }

}
