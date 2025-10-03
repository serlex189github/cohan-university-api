package co.cohan.university.api.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student",
       uniqueConstraints = {
           @UniqueConstraint(name = "uk_student_number", columnNames = "student_number")
       })
@PrimaryKeyJoinColumn(name = "id", foreignKey = @ForeignKey(name = "fk_student_person"))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Student extends Person {

    @Column(name = "student_number", nullable = false, length = 20, unique = true)
    private String studentNumber;

    @Column(name = "average_mark", precision = 5, scale = 2)
    private java.math.BigDecimal averageMark;

}
