package com.unimag.service;

import com.unimag.DTO.TagDTO.*;
import com.unimag.entidades.Tag;

import java.util.List;

public interface TagService {

    tagResponse create(tagCreateRequest request);
    tagResponse  get(Long id);
    List<tagResponse > List();
    tagResponse update(Long id, tagUpdateRequest request);
    void delete(Long id);
    Tag findById(Long id);
    Tag findTagByName(String name);
}
