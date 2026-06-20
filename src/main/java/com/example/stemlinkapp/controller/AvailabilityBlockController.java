package com.example.stemlinkapp.controller;

import com.example.stemlinkapp.dto.AvailabilityBlockDTO;
import com.example.stemlinkapp.service.AvailabilityBlockService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/mentors")
public class AvailabilityBlockController {

    private final AvailabilityBlockService availabilityBlockService;

    public AvailabilityBlockController(AvailabilityBlockService availabilityBlockService) {
        this.availabilityBlockService = availabilityBlockService;
    }

    @GetMapping("/{id}/availability")
    public ResponseEntity<List<AvailabilityBlockDTO>> getAvailability(@PathVariable Long id) {
        return ResponseEntity.ok(availabilityBlockService.getBlocksByMentor(id));
    }

    @Secured("ROLE_MENTOR")
    @PostMapping("/me/availability")
    public ResponseEntity<AvailabilityBlockDTO> createBlock(
            @Valid @RequestBody AvailabilityBlockDTO dto,
            Principal principal) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(availabilityBlockService.createBlock(principal.getName(), dto));
    }

    @Secured("ROLE_MENTOR")
    @DeleteMapping("/me/availability/{id}")
    public ResponseEntity<Void> deleteBlock(@PathVariable Long id, Principal principal) {
        availabilityBlockService.deleteBlock(principal.getName(), id);
        return ResponseEntity.noContent().build();
    }
}
