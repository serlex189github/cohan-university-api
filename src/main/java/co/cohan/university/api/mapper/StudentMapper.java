package co.cohan.university.api.mapper;

import org.mapstruct.*;
import co.cohan.university.api.dto.StudentDTO;
import co.cohan.university.api.entity.Student;

@Mapper(componentModel = "spring", uses = {PersonMapper.class, AddressMapper.class})
public interface StudentMapper {
    StudentDTO toDto(Student entity);
    Student toEntity(StudentDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mappings({
            @Mapping(target = "id", ignore = true),       // no tocar el id
            @Mapping(target = "address", ignore = true),  // address se maneja en el service
            @Mapping(target = "role", ignore = true)      // lo forzamos a STUD en el service
    })
    void updateFromDto(StudentDTO dto, @MappingTarget Student entity);
}
