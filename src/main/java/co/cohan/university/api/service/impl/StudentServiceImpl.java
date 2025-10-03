package co.cohan.university.api.service.impl;

import co.cohan.university.api.entity.Address;
import co.cohan.university.api.mapper.AddressMapper;
import co.cohan.university.api.repository.AddressRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import co.cohan.university.api.dto.*;
import co.cohan.university.api.entity.Student;
import co.cohan.university.api.exception.NotFoundException;
import co.cohan.university.api.mapper.StudentMapper;
import co.cohan.university.api.repository.StudentRepository;
import co.cohan.university.api.service.StudentService;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    private final StudentMapper mapper;

    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    @Override
    @Transactional
    public StudentDTO create(StudentDTO dto) {
        if (dto.getAddress() == null) {
            throw new IllegalArgumentException("Address is required to create a student.");
        }

        // 1) Persistir Address primero (no hay cascade desde Person hacia Address)
        Address savedAddress = addressRepository.save(addressMapper.toEntity(dto.getAddress()));

        // 2) Mapear Student desde el DTO y completar datos base
        Student entity = mapper.toEntity(dto);
        entity.setId(null);                      // asegurar INSERT
        entity.setRole("STUD");         // rol fijo para Student
        entity.setAddress(savedAddress);         // usar la Address ya persistida

        // 3) Guardar Student -> Hibernate inserta en 'person' y luego en 'student' (JOINED)
        Student saved = repository.save(entity);

        return mapper.toDto(saved);
    }

    @Override
    public StudentDTO get(Long id) {
        Student s = repository.findById(id).orElseThrow(() -> new NotFoundException("Student %d not found".formatted(id)));
        return mapper.toDto(s);
    }

    @Override
    @Transactional
    public StudentDTO update(Long id, StudentDTO dto) {
        Student existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student %d not found".formatted(id)));

        // 1) Actualiza campos de Student/Person sobre la INSTANCIA gestionada
        mapper.updateFromDto(dto, existing);

        // 2) Address: crear si no hay, o actualizar en sitio si existe
        if (dto.getAddress() != null) {
            if (existing.getAddress() == null) {
                Address newAddress = addressRepository.save(addressMapper.toEntity(dto.getAddress()));
                existing.setAddress(newAddress);
            } else {
                addressMapper.updateFromDto(dto.getAddress(), existing.getAddress());
                // no hace falta save() aquí: dirty checking dentro de @Transactional
            }
        }

        // 3) Asegurar el rol
        existing.setRole("STUD");

        Student saved = repository.save(existing);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public void delete(Long id)  {
        Student existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student %d not found".formatted(id)));

        Long addressId = (existing.getAddress() != null) ? existing.getAddress().getId() : null;

        repository.delete(existing);
        repository.flush(); // asegura orden de deletes en la DB

        if (addressId != null) {
            addressRepository.deleteById(addressId);
        }
    }

    @Override
    public PageResponse<StudentDTO> list(int page, int size, String sort) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort == null ? "id" : sort));
        Page<Student> p = repository.findAll(pageable);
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
