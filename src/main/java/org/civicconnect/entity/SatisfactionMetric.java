package org.civicconnect.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "satisfaction_metric")
@Schema(description = "Satisfaction metric submitted for a government department")
public class SatisfactionMetric {

    @Id
    @Column(name = "metric_id")
    @Schema(description = "Auto-generated unique metric ID", example = "abc123-uuid",
            accessMode = Schema.AccessMode.READ_ONLY)
    private String metricId;

    @NotBlank(message = "Department ID must not be blank")
    @Column(name = "department_id", nullable = false)
    @Schema(description = "ID of the department being evaluated", example = "DEPT-001", required = true)
    private String departmentId;

    @Min(value = 1, message = "Score must be at least 1")
    @Max(value = 10, message = "Score must be at most 10")
    @Column(name = "score", nullable = false)
    @Schema(description = "Satisfaction score from 1 (Very Poor) to 10 (Excellent)", example = "8", required = true)
    private int score;

    @Column(name = "date", updatable = false)
    @Schema(description = "Date and time the metric was recorded", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime date;

    @NotBlank(message = "Status must not be blank")
    @Pattern(regexp = "PENDING|REVIEWED|ACTIONED",
            message = "Status must be one of: PENDING, REVIEWED, ACTIONED")
    @Column(name = "status", nullable = false)
    @Schema(description = "Processing status of the metric", example = "PENDING",
            allowableValues = {"PENDING", "REVIEWED", "ACTIONED"})
    private String status;

    public SatisfactionMetric() {
        this.metricId = UUID.randomUUID().toString();
        this.date = LocalDateTime.now();
    }

    public String getMetricId() { return metricId; }
    public void setMetricId(String metricId) { this.metricId = metricId; }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
