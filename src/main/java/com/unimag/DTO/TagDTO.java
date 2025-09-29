package com.unimag.DTO;

import java.io.Serializable;
import java.util.Set;

public class TagDTO {

    public record tagCreateRequest(String name, Set<Long> flightIds) implements Serializable {}
<<<<<<< HEAD
    public record tagUpdateRequest(Long tagId, String name, Set<Long> flightIds) implements Serializable {}
=======
    public record tagUpdateRequest(Long tagId, String name) implements Serializable {}
>>>>>>> f838429f5cfe735346ff2273db63e2439d389b05
    public record tagResponse(Long tagId, String name, Object o) implements Serializable {}
}
