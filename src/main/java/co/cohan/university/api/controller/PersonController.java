package co.cohan.university.api.controller;

import co.cohan.university.api.dto.*;
import co.cohan.university.api.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/persons")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService service;

    @PostMapping
    public ResponseEntity<PersonDTO> create(@Validated @RequestBody PersonDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping("/{id}")
    public PersonDTO get(@PathVariable("id") Long id) {
        return service.get(id); }

    @PutMapping("/{id}")
    public PersonDTO update(@PathVariable("id") Long id, @Validated @RequestBody PersonDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public PageResponse<PersonDTO> list(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sort", required = false) String sort)  {
        return service.list(page, size, sort);
    }
}
