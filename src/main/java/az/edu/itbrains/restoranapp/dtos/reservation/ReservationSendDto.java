package az.edu.itbrains.restoranapp.dtos.reservation;

import az.edu.itbrains.restoranapp.enums.NumberOfPeople;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservationSendDto {
    private Long id;
    @NotNull
    @Size(min = 3, max = 30, message = "Ad minimum 3 maksimum 30 simvoldan ibaret olmalidir.")
    private String name;
    @NotNull
    @Pattern(regexp = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$",message = "Email formati duzgun deyil")
    private String email;
    @NotNull
    @Future(message = "Reservation date must be in the future!")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime dateTime;
    private NumberOfPeople  numberOfPeople;
    @NotNull
    @Size(min = 10, max = 500, message = "Xususi istek minimum 10 maksimum 500  simvoldan ibaret olmalidir.")
    private String specialRequest;

}
