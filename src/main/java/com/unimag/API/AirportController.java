package com.unimag.API;

import com.unimag.DTO.AirportDTO;
import com.unimag.service.AirportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;


@RestController
@RequestMapping("/api/bookItems")
@RequiredArgsConstructor
@Validated

public class AirportController {
    private AirportService airportService;

    @PostMapping
    public ResponseEntity<AirportDTO.AirportResponse> createAirline(@Valid @RequestBody AirportDTO.AirportCreateRequest request,
                                                                    UriComponentsBuilder uriComponentsBuilder) {
        var body = airportService.create(request);
        var location = uriComponentsBuilder.path("/api/airlines/{id}").buildAndExpand(body).toUri();
        return ResponseEntity.created(location).body(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AirportDTO.AirportResponse> getAirline(@PathVariable long id) {
        return ResponseEntity.ok(airportService.get(id));
    }

    @GetMapping
    public ResponseEntity<List<AirportDTO.AirportResponse>> getAllAirlines(@RequestParam(defaultValue = "0")int page,
                                                                           @RequestParam(defaultValue = "10")int size) {
        var result = airportService.list(String.valueOf(PageRequest.of(page,size, Sort.by("id").ascending())));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/by-code")
    public ResponseEntity<AirportDTO.AirportResponse> getByCode(@RequestParam String code) {
        return ResponseEntity.ok(airportService.get(code));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AirportDTO.AirportResponse> update(@PathVariable long id,
                                                             @Valid@RequestBody AirportDTO.AirportUpdateRequest request) {
        return ResponseEntity.ok(airportService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<AirportDTO.AirportResponse> delete(@PathVariable long id) {
        airportService.delete(id);
        return ResponseEntity.noContent().build();
    }


}
