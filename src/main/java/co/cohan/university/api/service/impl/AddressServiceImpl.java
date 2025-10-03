package co.cohan.university.api.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import co.cohan.university.api.dto.*;
import co.cohan.university.api.entity.Address;
import co.cohan.university.api.exception.NotFoundException;
import co.cohan.university.api.mapper.AddressMapper;
import co.cohan.university.api.repository.AddressRepository;
import co.cohan.university.api.service.AddressService;

@Service @RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository repository;
    private final AddressMapper mapper;

    @Override
    public AddressDTO create(AddressDTO dto) {
        Address saved = repository.save(mapper.toEntity(dto));
        return mapper.toDto(saved);
    }

    @Override
    public AddressDTO get(Long id) {
        Address a = repository.findById(id).orElseThrow(() -> new NotFoundException("Address %d not found".formatted(id)));
        return mapper.toDto(a);
    }

    @Override
    public AddressDTO update(Long id, AddressDTO dto) {
        Address existing = repository.findById(id).orElseThrow(() -> new NotFoundException("Address %d not found".formatted(id)));
        Address toSave = mapper.toEntity(dto);
        toSave.setId(existing.getId());
        return mapper.toDto(repository.save(toSave));
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new NotFoundException("Address %d not found".formatted(id));
        repository.deleteById(id);
    }

    @Override
    public PageResponse<AddressDTO> list(int page, int size, String sort) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort == null ? "id" : sort));
        Page<Address> p = repository.findAll(pageable);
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
