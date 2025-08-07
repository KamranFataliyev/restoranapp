package az.edu.itbrains.restoranapp.services.impls;

import az.edu.itbrains.restoranapp.dtos.contact.ContactSendDto;
import az.edu.itbrains.restoranapp.dtos.reservation.ReservationSendDto;
import az.edu.itbrains.restoranapp.enums.NumberOfPeople;
import az.edu.itbrains.restoranapp.models.Contact;
import az.edu.itbrains.restoranapp.models.Reservation;
import az.edu.itbrains.restoranapp.repositories.ReservationRepository;
import az.edu.itbrains.restoranapp.services.ReservationService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final ModelMapper modelMapper;

    public ReservationServiceImpl(ReservationRepository reservationRepository, ModelMapper modelMapper) {
        this.reservationRepository = reservationRepository;
        this.modelMapper = modelMapper;
    }



    @Override
    public void sendEmail(ReservationSendDto reservationSendDto) {
        Reservation reservation = new Reservation();
        reservation.setEmail(reservationSendDto.getEmail());
        reservation.setName(reservationSendDto.getName());
        reservation.setDateTime(reservationSendDto.getDateTime());
        reservation.setSpecialRequest(reservationSendDto.getSpecialRequest());
        reservation.setNumberOfPeople(reservationSendDto.getNumberOfPeople());
        reservationRepository.save(reservation);
    }

    @Override
    public List<ReservationSendDto> getAdminService() {
        List<Reservation> findReservations = reservationRepository.findAll();
        List<ReservationSendDto> reservations = findReservations.stream().map(reservation -> modelMapper.map(reservation,ReservationSendDto.class)).collect(Collectors.toList());
        return reservations;
    }

    @Override
    public ReservationSendDto getViewReservation(Long id) {
        Reservation findReservation = reservationRepository.findById(id).orElseThrow();
            ReservationSendDto reservationSendDto = new ReservationSendDto(findReservation.getId(), findReservation.getName(),findReservation.getEmail(),findReservation.getDateTime(),findReservation.getNumberOfPeople(), findReservation.getSpecialRequest());
        return reservationSendDto;
    }

    @Override
    public void removeReservation(Long id) {
        Reservation reservation= reservationRepository.findById(id).orElseThrow();
        reservationRepository.delete(reservation);
    }

    @Override
    public long count() {
        return reservationRepository.count();
    }


}
