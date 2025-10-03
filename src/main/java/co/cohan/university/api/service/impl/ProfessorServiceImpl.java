package co.cohan.university.api.service.impl;

import co.cohan.university.api.entity.Address;
import co.cohan.university.api.mapper.AddressMapper;
import co.cohan.university.api.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import co.cohan.university.api.dto.*;
import co.cohan.university.api.entity.Professor;
import co.cohan.university.api.exception.NotFoundException;
import co.cohan.university.api.mapper.ProfessorMapper;
import co.cohan.university.api.repository.ProfessorRepository;
import co.cohan.university.api.service.ProfessorService;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class ProfessorServiceImpl implements ProfessorService {

    private final ProfessorRepository repository;
    private final ProfessorMapper mapper;

    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    @Override
    public ProfessorDTO create(ProfessorDTO dto) {
        if (dto.getAddress() == null) {
            throw new IllegalArgumentException("Address is required to create a professor.");
        }
        Address savedAddress = addressRepository.save(addressMapper.toEntity(dto.getAddress()));

        // 2) Mapear el Professor desde el DTO y completar datos base
        Professor entity = mapper.toEntity(dto);
        entity.setId(null);                                // asegurar INSERT
        entity.setRole("PROF");                   // rol fijo
        entity.setAddress(savedAddress);                   // usar la address ya persistida

        // 3) Guardar el Professor -> Hibernate inserta en person y luego en professor
        Professor saved = repository.save(entity);

        return mapper.toDto(saved);
    }

    @Override
    public ProfessorDTO get(Long id) {
        Professor p = repository.findById(id).orElseThrow(() -> new NotFoundException("Professor %d not found".formatted(id)));
        return mapper.toDto(p);
    }

    @Override
    @Transactional
    public ProfessorDTO update(Long id, ProfessorDTO dto) {
        Professor existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Professor %d not found".formatted(id)));

        // Actualiza SOLO los campos de Professor/Person sobre la instancia existente
        mapper.updateFromDto(dto, existing);

        // Actualizar Address (crear si no existe; actualizar si existe)
        if (dto.getAddress() != null) {
            if (existing.getAddress() == null) {
                Address newAddress = addressRepository.save(addressMapper.toEntity(dto.getAddress()));
                existing.setAddress(newAddress);
            } else {
                addressMapper.updateFromDto(dto.getAddress(), existing.getAddress());
                addressRepository.save(existing.getAddress());
            }
        }

        // Asegura el rol
        existing.setRole("PROF");

        Professor saved = repository.save(existing);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Professor existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Professor %d not found".formatted(id)));

        Long addressId = (existing.getAddress() != null) ? existing.getAddress().getId() : null;

        // 1) Borra el profesor (DB borrará person por ON DELETE CASCADE)
        repository.delete(existing);

        // 2) Fuerza el flush para que el DELETE de person ocurra antes de borrar address
        repository.flush();

        // 3) Borra la dirección (ya no está referenciada)
        if (addressId != null) {
            addressRepository.deleteById(addressId);
        }
    }

    @Override
    public PageResponse<ProfessorDTO> list(int page, int size, String sort) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort == null ? "id" : sort));
        Page<Professor> p = repository.findAll(pageable);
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
