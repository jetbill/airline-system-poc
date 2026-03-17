package com.airline.reservation.infrastructure.adapter.in.kafka;
import com.airline.reservation.domain.port.in.ProcessOrderUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


import java.util.function.Consumer;

@Configuration
public class ReservationEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(ReservationEventConsumer.class);

    // El nombre del Bean ("processReservation") DEBE coincidir con el prefijo en el application.yml
    // (processReservation-in-0)
    @Bean
    public Consumer<ReservationCreatedEvent> processReservation(ProcessOrderUseCase processOrderUseCase) {
        return event -> {
            log.info("¡Evento recibido desde Kafka! Reserva ID: {}, Vuelo: {}", event.getId(), event.getFlightNumber());
            // Llamamos a nuestro caso de uso
            processOrderUseCase.process(event.getId());
        };
    }
}
