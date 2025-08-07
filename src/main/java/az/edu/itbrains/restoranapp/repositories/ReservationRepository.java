package az.edu.itbrains.restoranapp.repositories;

import az.edu.itbrains.restoranapp.models.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
