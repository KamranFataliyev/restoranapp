package az.edu.itbrains.restoranapp.dtos.testimonial;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestimonialAdminDto {
    private Long id;
    private String clientName;
    private String profession;
    private String review;
    private String imageUrl;
}
