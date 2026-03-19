package org.civicconnect.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.civicconnect.entity.Citizen;
import org.civicconnect.service.CitizenService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citizen")
@Tag(name = "Citizen", description = "APIs for managing registered citizens")
public class CitizenController {

    private final CitizenService citizenService;

    public CitizenController(CitizenService citizenService) {
        this.citizenService = citizenService;
    }

    @Operation(summary = "Register a new citizen",
            description = "Adds a new citizen record to the system")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Citizen registered successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid citizen data")
    })
    @PostMapping
    public ResponseEntity<Citizen> addCitizen(
            @Valid @RequestBody Citizen citizen) {
        return ResponseEntity.status(HttpStatus.CREATED).body(citizenService.saveCitizen(citizen));
    }

    @Operation(summary = "Get all citizens",
            description = "Retrieves a list of all registered citizens")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Citizens retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "No citizens found")
    })
    @GetMapping
    public ResponseEntity<List<Citizen>> getCitizens() {
        return ResponseEntity.ok(citizenService.getAllCitizens());
    }

    @Operation(summary = "Get citizen by ID",
            description = "Retrieves a specific citizen by their ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Citizen found"),
            @ApiResponse(responseCode = "404", description = "Citizen not found with given ID")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Citizen> getCitizenById(
            @Parameter(description = "Unique citizen ID", example = "1")
            @PathVariable Long id) {
        return ResponseEntity.ok(citizenService.getCitizenById(id));
    }
}
