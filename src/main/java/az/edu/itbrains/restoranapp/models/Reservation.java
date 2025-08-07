package az.edu.itbrains.restoranapp.models;

import az.edu.itbrains.restoranapp.enums.NumberOfPeople;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private LocalDateTime dateTime;
    private NumberOfPeople numberOfPeople;
    @Column(columnDefinition = "TEXT")
    private String specialRequest;
}
