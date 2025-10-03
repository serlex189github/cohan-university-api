package co.cohan.university.api.service;

import co.cohan.university.api.dto.*;
public interface AddressService {
    AddressDTO create(AddressDTO dto);
    AddressDTO get(Long id);
    AddressDTO update(Long id, AddressDTO dto);
    void delete(Long id);
    PageResponse<AddressDTO> list(int page, int size, String sort);
}
