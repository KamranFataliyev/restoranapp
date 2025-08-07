package az.edu.itbrains.restoranapp.repositories;

import az.edu.itbrains.restoranapp.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
