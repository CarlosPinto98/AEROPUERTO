package com.unimag.API;


import com.unimag.DTO.FlightDTO;
import com.unimag.service.FlightService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
@Validated

public class FlightController {

    private final FlightService flightService;

    @PostMapping
    public ResponseEntity<FlightDTO.flightResponse> createFlight(@Valid @RequestBody FlightDTO.flightCreateRequest request, UriComponentsBuilder uriComponentsBuilder) {
        var body = flightService.create(request);
        var location = uriComponentsBuilder.path("/api/flights/{id}").buildAndExpand(body).toUri();
        return ResponseEntity.created(location).body(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FlightDTO.flightResponse> getFlight(@PathVariable long id) {
        return ResponseEntity.ok(flightService.getFlight(id));
    }

    @GetMapping
    public ResponseEntity<Page<FlightDTO.flightResponse>> getAllAirlines(@RequestParam(defaultValue = "0")int page, @RequestParam(defaultValue = "10")int size){
        var result = flightService.list(PageRequest.of(page,size, Sort.by("id").ascending()));
        return ResponseEntity.ok().body(result);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<FlightDTO.flightResponse> updateFlight(@PathVariable long id, @Valid @RequestBody FlightDTO.flightUpdateRequest request){
        return ResponseEntity.ok(flightService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<FlightDTO.flightResponse> deleteFlight(@PathVariable long id){
        flightService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
