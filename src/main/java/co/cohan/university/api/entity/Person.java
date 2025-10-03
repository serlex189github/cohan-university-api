package co.cohan.university.api.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "person",
       uniqueConstraints = {
           @UniqueConstraint(name = "uk_person_document_id", columnNames = "document_id"),
           @UniqueConstraint(name = "uk_person_address", columnNames = "address_id")
       })
@Inheritance(strategy = InheritanceType.JOINED)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Person {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "document_id", nullable = false, length = 20, unique = true)
    private String documentId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "email_address", length = 100)
    private String emailAddress;

    @Column(name = "role", nullable = false, length = 4)
    private String role;

    @OneToOne(optional = false)
    @JoinColumn(name = "address_id", nullable = false, unique = true,
            foreignKey = @ForeignKey(name = "fk_person_address"))
    private Address address;
}
