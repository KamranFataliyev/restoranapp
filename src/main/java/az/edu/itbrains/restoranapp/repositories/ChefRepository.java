package az.edu.itbrains.restoranapp.repositories;

import az.edu.itbrains.restoranapp.models.Chef;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChefRepository extends JpaRepository<Chef, Long> {
}
