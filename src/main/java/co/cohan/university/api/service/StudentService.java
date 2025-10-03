package co.cohan.university.api.service;

import co.cohan.university.api.dto.*;
public interface StudentService {
    StudentDTO create(StudentDTO dto);
    StudentDTO get(Long id);
    StudentDTO update(Long id, StudentDTO dto);
    void delete(Long id);
    PageResponse<StudentDTO> list(int page, int size, String sort);
}
