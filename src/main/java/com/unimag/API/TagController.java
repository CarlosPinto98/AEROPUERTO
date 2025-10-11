package com.unimag.API;


import com.unimag.DTO.TagDTO;
import com.unimag.entidades.Tag;
import com.unimag.service.TagService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/api/Tags")
@RequiredArgsConstructor
@Validated

public class TagController {
   private TagService tagService;

    @PostMapping
    public ResponseEntity<TagDTO.tagResponse> createTag(@Valid @RequestBody TagDTO.tagCreateRequest request, UriComponentsBuilder uriComponentsBuilder) {
        var body = tagService.create(request);
        var location = uriComponentsBuilder.path("/api/Tags/{id}").buildAndExpand(body).toUri();
        return ResponseEntity.created(location).body(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TagDTO.tagResponse> getTag(@PathVariable long id) {
        return ResponseEntity.ok(tagService.get(id));
    }

    @GetMapping("/by-name")
    public ResponseEntity<Tag> get(@RequestParam String email) {
        return ResponseEntity.ok(tagService.findTagByName(email));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TagDTO.tagResponse> delete(@PathVariable long id) {
        tagService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TagDTO.tagResponse> update(@PathVariable Long id, @Valid @RequestBody TagDTO.tagUpdateRequest updateRequest) {
        return ResponseEntity.ok(tagService.update(id,updateRequest));
    }

}
