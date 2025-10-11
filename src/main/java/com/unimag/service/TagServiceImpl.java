package com.unimag.service;

import com.unimag.DTO.TagDTO.*;
import com.unimag.entidades.Tag;
import com.unimag.exception.NotFoundException;
import com.unimag.mappers.TagMapper;
import com.unimag.repository.TagRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;




@Service
@Transactional
@RequiredArgsConstructor

public class TagServiceImpl implements TagService {

    private final TagMapper tagMapper;
    private final TagRepository tagRepository;

    @Override
    public tagResponse create(tagCreateRequest createRequest) {
        Tag tagSave  = tagMapper.toEntity(createRequest);
        return tagMapper.toDTO(tagSave);
    }

    @Override
    public tagResponse get(Long id) {
        return tagMapper.toDTO(findById(id));
    }

    @Override
    public List<tagResponse> List() {
        var tags = tagRepository.findAll();
        return tags.stream().map(tagMapper::toDTO).toList();
    }

    @Override
    public tagResponse update(Long id, tagUpdateRequest updateRequest) {
        var tag = tagRepository.findById(id).orElseThrow( () -> new NotFoundException("Tag %d not found".formatted(id)));
        tagMapper.updateRequest(updateRequest,tag);
        return tagMapper.toDTO(tag);
    }

    @Override
    public void delete(Long id) {
        TagRepository.deleteById(id);
    }

    @Override
    public Tag findById(Long id) {
        return tagRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Tag no encontrado"));
    }

    @Override
    public Tag findTagByName(String name) {
        return tagRepository.findTagByNameIgnoreCase(name).orElseThrow(() -> new EntityNotFoundException("Tag no encontrado"));
    }
}
