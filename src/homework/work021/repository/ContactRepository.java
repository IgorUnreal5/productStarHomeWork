package work021.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import work021.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}