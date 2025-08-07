package az.edu.itbrains.restoranapp.services;

import az.edu.itbrains.restoranapp.dtos.reservation.ReservationSendDto;
import az.edu.itbrains.restoranapp.models.Reservation;

import java.util.List;

public interface ReservationService {

    void sendEmail(ReservationSendDto reservationSendDto);

    List<ReservationSendDto> getAdminService();

    ReservationSendDto getViewReservation(Long id);

    void removeReservation(Long id);

    long count();
}
