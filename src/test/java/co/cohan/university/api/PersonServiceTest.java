package co.cohan.university.api;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import co.cohan.university.api.dto.AddressDTO;
import co.cohan.university.api.dto.PersonDTO;
import co.cohan.university.api.entity.Address;
import co.cohan.university.api.entity.Person;
import co.cohan.university.api.mapper.AddressMapper;
import co.cohan.university.api.mapper.PersonMapper;
import co.cohan.university.api.repository.AddressRepository;
import co.cohan.university.api.repository.PersonRepository;
import co.cohan.university.api.service.PersonService;
import co.cohan.university.api.service.ProfessorService;
import co.cohan.university.api.service.StudentService;
import co.cohan.university.api.service.impl.PersonServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PersonServiceTest {

    @Mock PersonRepository repo;
    @Mock PersonMapper mapper;
    @Mock AddressRepository addressRepo;
    @Mock AddressMapper addressMapper;
    @Mock StudentService studentService;
    @Mock ProfessorService professorService;

    @InjectMocks PersonServiceImpl service; // <- Mockito arma el ctor con TODOS los mocks

    @Test
    void createPerson_ok() {
        // DTO de entrada con ADDRESS (obligatorio)
        PersonDTO dto = new PersonDTO();
        dto.setDocumentId("CC1");
        dto.setName("Test");

        AddressDTO addrDto = new AddressDTO();
        addrDto.setStreet("Calle 1");
        addrDto.setCity("Bogotá");
        dto.setAddress(addrDto);

        // Entidades simuladas
        Address addr = new Address();
        addr.setId(10L);

        Person entity = new Person();
        entity.setDocumentId("CC1");
        entity.setName("Test");
        // entity.setRole(null); // se probaría el default PEND si quieres

        // Mocks
        when(addressMapper.toEntity(addrDto)).thenReturn(addr);
        when(addressRepo.save(addr)).thenReturn(addr);

        when(mapper.toEntity(dto)).thenReturn(entity);
        when(repo.save(any(Person.class))).thenAnswer(inv -> inv.getArgument(0));
        when(mapper.toDto(any(Person.class))).thenReturn(dto);

        // Act
        PersonDTO result = service.create(dto);

        // Assert
        assertNotNull(result);
        assertEquals("CC1", result.getDocumentId());
        verify(addressRepo).save(addr);
        verify(repo).save(any(Person.class));
    }
}
