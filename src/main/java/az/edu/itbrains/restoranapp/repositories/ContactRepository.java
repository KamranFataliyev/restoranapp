package az.edu.itbrains.restoranapp.repositories;

import az.edu.itbrains.restoranapp.models.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
