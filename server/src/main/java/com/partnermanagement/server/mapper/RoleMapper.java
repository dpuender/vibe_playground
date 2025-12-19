package com.partnermanagement.server.mapper;

import com.partnermanagement.server.entity.RoleEntity;
import com.partnermanagement.server.model.DTORole;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    DTORole toDto(RoleEntity entity);

    List<DTORole> toDtoList(List<RoleEntity> entities);

    @Mapping(target = "partners", ignore = true)
    @Mapping(target = "id", ignore = true)
    RoleEntity toEntity(DTORole dto);

    @Mapping(target = "partners", ignore = true)
    @Mapping(target = "id", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(DTORole dto, @MappingTarget RoleEntity entity);
}
