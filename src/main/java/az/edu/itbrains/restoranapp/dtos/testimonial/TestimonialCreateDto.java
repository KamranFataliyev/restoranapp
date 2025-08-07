package az.edu.itbrains.restoranapp.dtos.testimonial;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestimonialCreateDto {
    private String clientName;
    private String profession;
    private String review;
    private String imageUrl;
}
