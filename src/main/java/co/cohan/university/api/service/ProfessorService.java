package co.cohan.university.api.service;

import co.cohan.university.api.dto.*;
public interface ProfessorService {
    ProfessorDTO create(ProfessorDTO dto);
    ProfessorDTO get(Long id);
    ProfessorDTO update(Long id, ProfessorDTO dto);
    void delete(Long id);
    PageResponse<ProfessorDTO> list(int page, int size, String sort);
}
