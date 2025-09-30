package com.unimag.mappers;

import com.unimag.DTO.TagDTO;

import com.unimag.entidades.Tag;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface TagMapper {

    TagDTO.tagResponse toResponse(Tag tag);
    Tag toEntity(TagDTO.tagCreateRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(TagDTO tagDTO, @MappingTarget Tag tag);

}
