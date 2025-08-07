package az.edu.itbrains.restoranapp.repositories;

import az.edu.itbrains.restoranapp.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
