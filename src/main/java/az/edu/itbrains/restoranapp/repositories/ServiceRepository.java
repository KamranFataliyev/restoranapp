package az.edu.itbrains.restoranapp.repositories;

import az.edu.itbrains.restoranapp.models.Services;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<Services, Long> { // Yeni model adı
}
