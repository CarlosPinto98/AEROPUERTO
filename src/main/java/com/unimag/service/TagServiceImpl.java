package com.unimag.service;

import com.unimag.DTO.TagDTO;
import com.unimag.entidades.Tag;
import com.unimag.exception.NotFoundException;
import com.unimag.mappers.TagMapper;
import com.unimag.repository.TagRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;



@Service
@RequiredArgsConstructor
@Transactional

public class TagServiceImpl implements TagService {

    private final TagRepository repository;

    @Override
    public TagDTO.tagResponse create(TagDTO.tagCreateRequest request) {
        Tag tagSave  = repository.save(TagMapper.toEntity(request));
        return TagMapper.toResponse(tagSave);
    }

    @Override
    public TagDTO.tagResponse get(Long id) {
        return repository.findById(id)
                .map(TagMapper::toResponse)
                .orElseThrow( () -> new NotFoundException("Tag %d not found".formatted(id)));
    }

    @Override
    public List<TagDTO.tagResponse> List() {
        return repository.findAll()
                .stream().map(TagMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TagDTO.tagResponse update(Long id, TagDTO.tagUpdateRequest request) {
        var u = repository.findById(id).orElseThrow( () -> new NotFoundException("Tag %d not found".formatted(id)));

        TagMapper.path(u, request);
        return TagMapper.toResponse(u);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
