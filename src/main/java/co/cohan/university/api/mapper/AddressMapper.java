package co.cohan.university.api.mapper;

import org.mapstruct.*;
import co.cohan.university.api.dto.AddressDTO;
import co.cohan.university.api.entity.Address;

@Mapper(componentModel = "spring")
public interface AddressMapper {
    AddressDTO toDto(Address entity);
    Address toEntity(AddressDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true) // nunca tocar el id de la Address existente
    void updateFromDto(AddressDTO dto, @MappingTarget Address entity);

}
