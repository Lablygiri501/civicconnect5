package org.civicconnect.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "feedback")
@Schema(description = "Citizen feedback submitted against a service request")
public class Feedback {

    @Id
    @Column(name = "feedback_id")
    @Schema(description = "Auto-generated unique feedback ID", example = "uuid-xyz",
            accessMode = Schema.AccessMode.READ_ONLY)
    private String feedbackId;

    @NotBlank(message = "Request ID must not be blank")
    @Column(name = "request_id", nullable = false)
    @Schema(description = "ID of the service request this feedback belongs to",
            example = "REQ-2024-001", required = true)
    private String requestId;

    @NotBlank(message = "Citizen ID must not be blank")
    @Column(name = "citizen_id", nullable = false)
    @Schema(description = "ID of the citizen submitting the feedback", example = "CIT-101", required = true)
    private String citizenId;

    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating must be at most 5")
    @Schema(description = "Rating from 1 (Poor) to 5 (Excellent)", example = "4", required = true)
    private int rating;

    @Size(max = 500, message = "Comments must not exceed 500 characters")
    @Schema(description = "Optional detailed feedback comment", example = "Response was timely and professional")
    private String comments;

    @Column(name = "date", updatable = false)
    @Schema(description = "Timestamp when feedback was submitted", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime date;

    public Feedback() {
        this.feedbackId = UUID.randomUUID().toString();
        this.date = LocalDateTime.now();
    }

    public String getFeedbackId() { return feedbackId; }
    public void setFeedbackId(String feedbackId) { this.feedbackId = feedbackId; }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public String getCitizenId() { return citizenId; }
    public void setCitizenId(String citizenId) { this.citizenId = citizenId; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
}
