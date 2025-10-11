package com.unimag.API;


import com.unimag.DTO.PassengerDTO;
import com.unimag.service.PassengerService;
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
@RequestMapping("/api/passengers")
@RequiredArgsConstructor
@Validated


public class PassengerController {
    private  PassengerService passengerService;

    @PostMapping
    public ResponseEntity<PassengerDTO.passengerResponse> createPassenger(@Valid @RequestBody PassengerDTO.passengerCreateRequest request, UriComponentsBuilder uriComponentsBuilder) {
        var body = PassengerService.create(request);
        var location = uriComponentsBuilder.path("/api/passengers/{id}").buildAndExpand(body).toUri();
        return ResponseEntity.created(location).body(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PassengerDTO.passengerResponse> getPassenger(@PathVariable long id) {
        return ResponseEntity.ok(passengerService.get(id));
    }

    @GetMapping("/{by-Email}")
    public ResponseEntity<PassengerDTO.passengerResponse> getByEmail(@RequestParam String Email, @PathVariable("by-Email") String parameter) {
        return ResponseEntity.ok(passengerService.get(Long.valueOf(Email)));
    }

    @GetMapping
    public ResponseEntity<Page<PassengerDTO.passengerResponse>> getAllPassengers(@RequestParam(defaultValue = "0")int page,
                                                                                 @RequestParam(defaultValue = "10")int size){
        var result = passengerService.list(PageRequest.of(page, size, Sort.by("name").ascending()));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PassengerDTO.passengerResponse> update(@PathVariable long id,
                                                    @Valid@RequestBody PassengerDTO.passengerUpdateRequest request) {
        return ResponseEntity.ok(passengerService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PassengerDTO.passengerResponse> deletePassenger(@PathVariable long id) {
        passengerService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
