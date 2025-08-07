package az.edu.itbrains.restoranapp.dtos.testimonial;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestimonialUpdateDto {
    private String clientName;
    private String profession;
    private String review;
    private String imageUrl;
}
