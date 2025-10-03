package co.cohan.university.api.service.impl;

import co.cohan.university.api.entity.Address;
import co.cohan.university.api.mapper.AddressMapper;
import co.cohan.university.api.repository.AddressRepository;
import co.cohan.university.api.repository.ProfessorRepository;
import co.cohan.university.api.repository.StudentRepository;
import co.cohan.university.api.service.ProfessorService;
import co.cohan.university.api.service.StudentService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import co.cohan.university.api.dto.*;
import co.cohan.university.api.entity.Person;
import co.cohan.university.api.exception.NotFoundException;
import co.cohan.university.api.mapper.PersonMapper;
import co.cohan.university.api.repository.PersonRepository;
import co.cohan.university.api.service.PersonService;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository repository;
    private final PersonMapper mapper;

    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    private final StudentRepository studentRepository;
    private final ProfessorRepository professorRepository;






    @Override
    @Transactional
    public PersonDTO create(PersonDTO dto) {
        if (dto.getAddress() == null) {
            throw new IllegalArgumentException("Address is required to create a person.");
        }

        // 1) Persistir Address primero (no hay cascade desde Person → Address)
        Address savedAddress = addressRepository.save(addressMapper.toEntity(dto.getAddress()));

        // 2) Mapear Person y completar datos antes de guardar
        Person entity = mapper.toEntity(dto);
        entity.setId(null);                 // asegurar INSERT
        entity.setAddress(savedAddress);    // asociar la address creada


        // asigna un valor por defecto en caso de null.
        if (entity.getRole() == null) {
            entity.setRole("PEND");
        }

        Person saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public PersonDTO get(Long id) {
        Person p = repository.findById(id).orElseThrow(() -> new NotFoundException("Person %d not found".formatted(id)));
        return mapper.toDto(p);
    }

    @Override
    @Transactional
    public PersonDTO update(Long id, PersonDTO dto) {
        Person existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Person %d not found".formatted(id)));

        final String prevRole = existing.getRole() == null ? "PEND" : existing.getRole().trim().toUpperCase();
        final String newRole  = dto.getRole() == null ? prevRole : dto.getRole().trim().toUpperCase();

        // 1) Patch campos de Person
        mapper.updateFromDto(dto, existing);

        // 2) Address (crear o actualizar en sitio)
        if (dto.getAddress() != null) {
            if (existing.getAddress() == null) {
                Address newAddress = addressRepository.save(addressMapper.toEntity(dto.getAddress()));
                existing.setAddress(newAddress);
            } else {
                addressMapper.updateFromDto(dto.getAddress(), existing.getAddress());
            }
        }

        // 3) Si el NUEVO rol es PEND, borra la especialización previa (si existía)
        if ("PEND".equals(newRole)) {
            if ("STUD".equals(prevRole)) {
                // elimina SOLO la fila en student
                studentRepository.deleteByPersonId(existing.getId());
            } else if ("PROF".equals(prevRole)) {
                // elimina SOLO la fila en professor
                professorRepository.deleteByPersonId(existing.getId());
            }
            // Asegura que el rol quede en PEND
            existing.setRole("PEND");
        }

        Person saved = repository.save(existing);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Person existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Person %d not found".formatted(id)));

        // Guardamos el id de Address antes de borrar Person
        Long addressId = existing.getAddress() != null ? existing.getAddress().getId() : null;

        // 1) Borrar Person (la FK de student/professor tiene ON DELETE CASCADE → se borran solos)
        repository.delete(existing);

        // 2) Forzar el orden de borrado en DB (primero person, luego address)
        repository.flush(); // o inyecta EntityManager y usa entityManager.flush()

        // 3) Borrar Address (ya no está referenciada por person)
        if (addressId != null) {
            addressRepository.deleteById(addressId);
        }
    }

    @Override
    public PageResponse<PersonDTO> list(int page, int size, String sort) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort == null ? "id" : sort));
        Page<Person> p = repository.findAll(pageable);
        return new PageResponse<>(
                p.map(mapper::toDto).getContent(),
                p.getNumber(),
                p.getSize(),
                p.getTotalElements(),
                p.getTotalPages(),
                p.isFirst(),
                p.isLast()
        );
    }
}
