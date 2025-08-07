package az.edu.itbrains.restoranapp.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "chefs")
public class Chef {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String designation;
    private String instagramUrl;
    private String facebookUrl;
    private String linkedinUrl;
    @Column(length = 10000)
    private String imageUrl;
}
