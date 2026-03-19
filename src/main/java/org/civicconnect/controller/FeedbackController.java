package org.civicconnect.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.civicconnect.entity.Feedback;
import org.civicconnect.service.FeedbackService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feedback")
@Tag(name = "Feedback", description = "APIs for managing citizen feedback on service requests")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @Operation(summary = "Submit citizen feedback",
            description = "Saves a new feedback entry for a service request")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Feedback saved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping
    public ResponseEntity<Feedback> saveFeedback(
            @Valid @RequestBody Feedback feedback) {
        return ResponseEntity.status(HttpStatus.CREATED).body(feedbackService.saveFeedback(feedback));
    }

    @Operation(summary = "Get all feedback",
            description = "Retrieves all feedback records in the system")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Feedback list retrieved"),
            @ApiResponse(responseCode = "404", description = "No feedback records found")
    })
    @GetMapping
    public ResponseEntity<List<Feedback>> getAllFeedback() {
        return ResponseEntity.ok(feedbackService.getAllFeedback());
    }

    @Operation(summary = "Get feedback by request ID",
            description = "Retrieves all feedback associated with a specific service request")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Feedback found"),
            @ApiResponse(responseCode = "404", description = "No feedback found for given request ID")
    })
    @GetMapping("/request/{requestId}")
    public ResponseEntity<List<Feedback>> getFeedbackByRequestId(
            @Parameter(description = "ID of the service request", example = "REQ-2024-001")
            @PathVariable String requestId) {
        return ResponseEntity.ok(feedbackService.getFeedbackByRequestId(requestId));
    }

    @Operation(summary = "Get global average rating",
            description = "Calculates the average rating across all feedback entries")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Average rating calculated"),
            @ApiResponse(responseCode = "404", description = "No feedback available for calculation")
    })
    @GetMapping("/average")
    public ResponseEntity<Double> getAverageRating() {
        return ResponseEntity.ok(feedbackService.getAverageRating());
    }

    @Operation(summary = "Get average rating by request",
            description = "Calculates average rating for a specific service request")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Average rating calculated"),
            @ApiResponse(responseCode = "404", description = "No feedback found for given request ID")
    })
    @GetMapping("/request/{requestId}/average")
    public ResponseEntity<Double> getAverageRatingByRequest(
            @Parameter(description = "ID of the service request", example = "REQ-2024-001")
            @PathVariable String requestId) {
        return ResponseEntity.ok(feedbackService.getAverageRatingByRequestId(requestId));
    }
}
