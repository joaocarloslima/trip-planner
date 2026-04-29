package fiap.com.br.trip.repository;

import fiap.com.br.trip.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
