package com.unimag.mappers;

import com.unimag.DTO.TagDTO;

import com.unimag.entidades.Tag;

import org.mapstruct.*;


@Mapper(componentModel = "spring")
public interface TagMapper {

    TagDTO.tagResponse toResponse(Tag tag);
    Tag toEntity(TagDTO.tagCreateRequest createRequest);

    @Mapping(target = "tagId", source = "id")
    TagDTO.tagResponse toDTO(Tag entity);

    void updateRequest(TagDTO.tagUpdateRequest updateRequest, @MappingTarget Tag tag);
    void updateEntity(TagDTO tagDTO, @MappingTarget Tag tag);

}
