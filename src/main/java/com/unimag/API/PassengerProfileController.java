package com.unimag.API;

import com.unimag.DTO.PassengerProfileDTO;
import com.unimag.entidades.PassengerProfile;
import com.unimag.service.PassengerProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("api/passengerProfiles")
@RequiredArgsConstructor
@Validated

public class PassengerProfileController {

    private final PassengerProfileService service;
    private final PassengerProfileDTO passengerProfile;

    @PostMapping
    public ResponseEntity<PassengerProfileDTO> create(@Valid @RequestBody PassengerProfileDTO.passengerProfileCreateRequest req, UriComponentsBuilder uri) {
        var body = service.create(req);
        var location = uri.path("/api/passengerProfiles/{id}").buildAndExpand(PassengerProfileDTO.passengerProfileCreateRequest.class).toUri();
        return ResponseEntity.created(location).body(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PassengerProfile> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.get(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PassengerProfileDTO> update(@PathVariable Long id, @Valid @RequestBody PassengerProfileDTO.passengerProfileUpdateRequest updateRequest) {
        return ResponseEntity.ok(service.update(id, updateRequest));
    }
}
