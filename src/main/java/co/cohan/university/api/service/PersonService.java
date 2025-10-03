package co.cohan.university.api.service;

import co.cohan.university.api.dto.*;
public interface PersonService {
    PersonDTO create(PersonDTO dto);
    PersonDTO get(Long id);
    PersonDTO update(Long id, PersonDTO dto);
    void delete(Long id);
    PageResponse<PersonDTO> list(int page, int size, String sort);
}
