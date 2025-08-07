package az.edu.itbrains.restoranapp.models;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "contacts")
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String subject;
    @Column(length = 500)
    private String message;
}
