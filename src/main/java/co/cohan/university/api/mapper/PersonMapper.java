package co.cohan.university.api.mapper;

import org.mapstruct.*;
import co.cohan.university.api.dto.*;
import co.cohan.university.api.entity.*;

@Mapper(componentModel = "spring", uses = {AddressMapper.class})
public interface PersonMapper {
    PersonDTO toDto(Person entity);
    Person toEntity(PersonDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mappings({
            @Mapping(target = "id", ignore = true),        // no tocar el id
            @Mapping(target = "address", ignore = true)   // la address se maneja en el service
    })
    void updateFromDto(PersonDTO dto, @MappingTarget Person entity);

}
