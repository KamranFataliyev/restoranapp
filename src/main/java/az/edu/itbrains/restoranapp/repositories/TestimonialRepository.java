package az.edu.itbrains.restoranapp.repositories;

import az.edu.itbrains.restoranapp.models.Testimonial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestimonialRepository extends JpaRepository<Testimonial, Long> {
}
