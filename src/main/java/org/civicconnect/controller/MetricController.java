package org.civicconnect.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.civicconnect.entity.SatisfactionMetric;
import org.civicconnect.service.SatisfactionMetricService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/metrics")
@Tag(name = "Satisfaction Metrics", description = "APIs for managing department satisfaction metrics")
public class MetricController {

    private final SatisfactionMetricService metricService;

    public MetricController(SatisfactionMetricService metricService) {
        this.metricService = metricService;
    }

    @Operation(summary = "Submit a satisfaction metric",
            description = "Records a new satisfaction score for a department")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Metric saved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping
    public ResponseEntity<SatisfactionMetric> saveMetric(
            @Valid @RequestBody SatisfactionMetric metric) {
        SatisfactionMetric saved = metricService.saveMetric(metric);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Operation(summary = "Get all satisfaction metrics",
            description = "Returns a list of all recorded satisfaction metrics")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Metrics retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "No metrics found")
    })
    @GetMapping
    public ResponseEntity<List<SatisfactionMetric>> getAllMetrics() {
        return ResponseEntity.ok(metricService.getAllMetrics());
    }

    @Operation(summary = "Get metrics by department",
            description = "Retrieves all satisfaction metrics for a specific department")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Metrics found for department"),
            @ApiResponse(responseCode = "404", description = "No metrics found for given department ID")
    })
    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<SatisfactionMetric>> getMetricsByDepartment(
            @Parameter(description = "Unique ID of the department", example = "DEPT-001")
            @PathVariable String departmentId) {
        return ResponseEntity.ok(metricService.getMetricsByDepartment(departmentId));
    }

    @Operation(summary = "Get metrics by status",
            description = "Retrieves all metrics filtered by processing status")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Metrics found"),
            @ApiResponse(responseCode = "404", description = "No metrics found with given status")
    })
    @GetMapping("/status/{status}")
    public ResponseEntity<List<SatisfactionMetric>> getMetricsByStatus(
            @Parameter(description = "Status value: PENDING, REVIEWED, or ACTIONED", example = "PENDING")
            @PathVariable String status) {
        return ResponseEntity.ok(metricService.getMetricsByStatus(status));
    }

    @Operation(summary = "Get average score for a department",
            description = "Calculates the average satisfaction score for a specific department")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Average score calculated"),
            @ApiResponse(responseCode = "404", description = "No metrics found for given department ID")
    })
    @GetMapping("/department/{departmentId}/average")
    public ResponseEntity<Double> getAverageScoreByDepartment(
            @Parameter(description = "Unique ID of the department", example = "DEPT-001")
            @PathVariable String departmentId) {
        return ResponseEntity.ok(metricService.getAverageScoreByDepartment(departmentId));
    }
}
