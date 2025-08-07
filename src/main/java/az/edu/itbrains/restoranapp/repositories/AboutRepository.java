package az.edu.itbrains.restoranapp.repositories;

import az.edu.itbrains.restoranapp.models.About;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AboutRepository extends JpaRepository<About, Long> {
}
