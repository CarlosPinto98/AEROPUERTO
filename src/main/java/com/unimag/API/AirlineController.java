package com.unimag.API;


import com.unimag.DTO.AirlineDTO;
import com.unimag.DTO.AirportDTO;
import com.unimag.entidades.Airline;
import com.unimag.service.AirlineService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Value
@RestController
@RequestMapping("/api/airlines")
@RequiredArgsConstructor

public class AirlineController {

    private final AirlineService airlineService;

    @PostMapping
    public ResponseEntity<AirportDTO.AirportResponse> addAirline(@Valid @RequestBody AirlineDTO.airlineCreateRequest request,
                                                                 UriComponentsBuilder uriComponentsBuilder) {
        var body = airlineService.create(request);
        var location = uriComponentsBuilder.path("/api/airlines").buildAndExpand(body.code()).toUri();
        return ResponseEntity.created(location).body(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AirportDTO.AirportResponse> getAirline(@PathVariable Long id) {
        return ResponseEntity.ok(airlineService.get(id));
    }

    @GetMapping
    public ResponseEntity<List<AirportDTO.AirportResponse>> list(@RequestParam(defaultValue = "0") int page,
                                                                 @RequestParam(defaultValue = "10") int size) {
        var result = airlineService.lis(PageRequest.of(page, size, Sort.by("id").ascending()));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/by-code")
    public ResponseEntity<Airline> getByCode(@RequestParam String code) {
        return ResponseEntity.ok(airlineService.getByCode(Long.valueOf(code)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AirportDTO.AirportResponse> update(@PathVariable Long id,
                                                             @Valid@RequestBody AirlineDTO.airlineUpdateRequest request){
        return ResponseEntity.ok(airlineService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        airlineService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
