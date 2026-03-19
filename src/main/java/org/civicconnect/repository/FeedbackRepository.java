package org.civicconnect.repository;

import org.civicconnect.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, String> {

    // Find all feedback for a specific request
    List<Feedback> findByRequestId(String requestId);

    // Find all feedback submitted by a citizen
    List<Feedback> findByCitizenId(String citizenId);

    // Global average rating across all feedback
    @Query("SELECT AVG(f.rating) FROM Feedback f")
    Double getAverageRating();

    // Average rating for a specific request
    @Query("SELECT AVG(f.rating) FROM Feedback f WHERE f.requestId = :requestId")
    Double getAverageRatingByRequestId(@Param("requestId") String requestId);

    // Check if feedback exists for a request
    boolean existsByRequestId(String requestId);
}
