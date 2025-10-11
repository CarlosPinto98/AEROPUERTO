package com.unimag.API;

import com.unimag.DTO.SeatInventoryDTO;
import com.unimag.service.SeatIventoryService;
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
@RequestMapping("/api/SeatInventories")
@RequiredArgsConstructor
@Validated

public class SeatInventoryController {
    private SeatIventoryService seatIventoryService;

    @PostMapping
    public ResponseEntity<SeatInventoryDTO.seatInventoryResponse> creSeatInventoryResponseResponseEntity(@Valid @RequestBody SeatInventoryDTO.seatInventoryResponse request, UriComponentsBuilder uriComponentsBuilder) {
        SeatInventoryDTO.seatInventoryResponse body = seatIventoryService.create(request);
        var location = uriComponentsBuilder.path("/api/SeatInventories/{id}").buildAndExpand(body).toUri();
        return ResponseEntity.created(location).body(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SeatInventoryDTO.seatInventoryResponse> getSeatInventoryResponse(@PathVariable long id){
        return ResponseEntity.ok(seatIventoryService.get(id));
    }

    @GetMapping
    public ResponseEntity<Page<SeatInventoryDTO.seatInventoryResponse>> getAllSeatInventory(@RequestParam(defaultValue = "0")int page,
                                                                                            @RequestParam(defaultValue = "0")int size){
        var result = seatIventoryService.list(PageRequest.of(page, size, Sort.by("id").ascending()));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SeatInventoryDTO.seatInventoryResponse>update(@PathVariable long id,
                                                       @Valid @RequestBody SeatInventoryDTO.seatInventoryRequest req) {
        return ResponseEntity.ok(seatIventoryService.update(id,req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SeatInventoryDTO.seatInventoryResponse> deleteSeatInventoryResponse(@PathVariable long id) {
        seatIventoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
