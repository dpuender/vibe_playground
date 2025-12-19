package com.partnermanagement.server.mapper;

import com.partnermanagement.server.entity.PartnerEntity;
import com.partnermanagement.server.model.DTOPartner;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PartnerMapper {

    DTOPartner toDto(PartnerEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "roles", ignore = true)
    PartnerEntity toEntity(DTOPartner dto);

    List<DTOPartner> toDtoList(List<PartnerEntity> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(DTOPartner dto, @MappingTarget PartnerEntity entity);
}
