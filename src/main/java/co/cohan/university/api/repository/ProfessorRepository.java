package co.cohan.university.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import co.cohan.university.api.entity.Professor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
    Optional<Professor> findByProfessorNumber(String professorNumber);
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM student WHERE id = :personId", nativeQuery = true)
    void deleteByPersonId(@Param("personId") Long personId);
}
