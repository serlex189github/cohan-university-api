package co.cohan.university.api.mapper;

import org.mapstruct.*;
import co.cohan.university.api.dto.ProfessorDTO;
import co.cohan.university.api.entity.Professor;

@Mapper(componentModel = "spring", uses = {PersonMapper.class, AddressMapper.class})
public interface ProfessorMapper {
    ProfessorDTO toDto(Professor entity);
    Professor toEntity(ProfessorDTO dto);

    // Actualiza campos del Professor/Person sobre la MISMA instancia gestionada por JPA.
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mappings({
            @Mapping(target = "id", ignore = true),       // no pisar id
            @Mapping(target = "address", ignore = true),  // Address se actualiza aparte con AddressMapper
            @Mapping(target = "role", ignore = true)      // role lo forzamos en el service
    })
    void updateFromDto(ProfessorDTO dto, @MappingTarget Professor entity);
}
