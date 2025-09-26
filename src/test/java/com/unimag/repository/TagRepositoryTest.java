package com.unimag.repository;

import org.hibernate.mapping.Collection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

import static org.hamcrest.MatcherAssert.assertThat;


class TagRepositoryTest extends AbstractRepositoryPSQL {

    @Autowired
    private TagRepository tagRepository;


    @Test
    @DisplayName("Buscar etiqueta por nombre")
    void findTagByNameIgnoreCase() {

        String tagName = "Wi-Fi";
        tagRepository.save(Tag.builder().name(tagName).build());

        Optional<Tag> foundTag = tagRepository.findTagByNameIgnoreCase("wi-fi");

        assertThat(foundTag).isPresent();
        assertThat(foundTag.get().getName()).isEqualTo(tagName);
    }

    @Test
    @DisplayName("Retorna todos lso tags que estén en una lista dada")
    void findTagsByNameIn() {

        Tag tag1 = Tag.builder().name("on-time").build();
        Tag tag2 = Tag.builder().name("pet-friendly").build();
        Tag tag3 = Tag.builder().name("wifi").build();
        TagRepository.saveAll(List.of(tag1, tag2, tag3));

        Collection<String> namesToFind = List.of("on-time", "wifi");
        List<Tag> encontradoTags = tagRepository.findTagsByNameIn(namesToFind);

        assertThat(encontradoTags).hasSize(2);
        assertThat(encontradoTags).extracting(Tag::getName).containsExactlyInAnyOrder("on-time", "wifi");
    }
    }
}