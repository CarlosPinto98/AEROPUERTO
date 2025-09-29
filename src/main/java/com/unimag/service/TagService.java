package com.unimag.service;

import com.unimag.DTO.TagDTO;

import java.util.List;

public interface TagService {

    TagDTO.tagResponse create(TagDTO.tagCreateRequest request);
    TagDTO.tagResponse  get(Long id);
    List<TagDTO.tagResponse > List();
    TagDTO.tagResponse update(Long id, TagDTO.tagUpdateRequest request);
    void delete(Long id);
}
