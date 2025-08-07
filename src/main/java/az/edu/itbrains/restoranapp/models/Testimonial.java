package az.edu.itbrains.restoranapp.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "testimonials")
public class Testimonial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String clientName;
    private String profession;
    private String review;
    @Column(length = 10000)
    private String imageUrl;

//    @ManyToOne
//    private User user;

}
