package fiap.com.br.trip.tools;

import fiap.com.br.trip.model.Reservation;
import fiap.com.br.trip.repository.ReservationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ReservationTools {

    private final ReservationRepository reservationRepository;

    public ReservationTools(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Tool(name = "make_reservation", description = "Faz uma reserva em um restaurante")
    public void makeReservation(
           @ToolParam(description = "Os dados da reserva que o cliente deseja fazer") Reservation reservation
    ){
        log.info("Saving reservation: {}", reservation);
        reservation.setId(null);
        reservationRepository.save(reservation);
    }

}
