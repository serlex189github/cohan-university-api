package co.cohan.university.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import co.cohan.university.api.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {
    Optional<Person> findByDocumentId(String documentId);
    boolean existsByAddress_Id(Long addressId);
}
