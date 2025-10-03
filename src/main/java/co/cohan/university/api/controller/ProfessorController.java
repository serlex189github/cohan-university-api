package co.cohan.university.api.controller;

import co.cohan.university.api.dto.*;
import co.cohan.university.api.service.ProfessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/professors")
@RequiredArgsConstructor
public class ProfessorController {

    private final ProfessorService service;

    @PostMapping
    public ResponseEntity<ProfessorDTO> create(@Validated @RequestBody ProfessorDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping("/{id}")
    public ProfessorDTO get(@PathVariable("id") Long id) { return service.get(id); }

    @PutMapping("/{id}")
    public ProfessorDTO update(@PathVariable("id") Long id, @Validated @RequestBody ProfessorDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public PageResponse<ProfessorDTO> list(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sort", required = false) String sort) {
        return service.list(page, size, sort);
    }
}
