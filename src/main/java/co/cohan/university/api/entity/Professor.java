package co.cohan.university.api.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "professor",
       uniqueConstraints = { @UniqueConstraint(name = "uk_professor_number", columnNames = "professor_number") })
@PrimaryKeyJoinColumn(name = "id", foreignKey = @ForeignKey(name = "fk_professor_person"))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Professor extends Person {

    @Column(name = "professor_number", nullable = false, length = 20, unique = true)
    private String professorNumber;

    @Column(nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal salary;

}
