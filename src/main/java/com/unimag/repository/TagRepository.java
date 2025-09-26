package com.unimag.repository;

import com.unimag.entidades.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TagRepository extends JpaRepository<Tag,Long> {
    //  - Busca una etiqueta por nombre (“promo”, “eco”, “red-eye”).

    @Query("SELECT t " +
            "FROM Tag t " +
            "WHERE t.name = :tagName")

    Optional<Tag> findTagByNameIgnoreCase(String name);

    // - Retorna todas las TagRepository cuyos nombres estén en la lista dada.

    @Query("SELECT t " +
            "FROM Tag t " +
            "WHERE t.name IN :names")

    List<Tag> findTagsByNameIn(@Param("names") List<String> names);


}
