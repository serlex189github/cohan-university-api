package co.cohan.university.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import co.cohan.university.api.entity.Student;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByStudentNumber(String studentNumber);
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM student WHERE id = :personId", nativeQuery = true)
    void deleteByPersonId(@Param("personId") Long personId);
}
