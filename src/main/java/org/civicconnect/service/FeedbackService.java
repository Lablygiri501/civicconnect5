package org.civicconnect.service;

import org.civicconnect.entity.Feedback;
import org.civicconnect.exception.ResourceNotFoundException;
import org.civicconnect.repository.FeedbackRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    public Feedback saveFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public List<Feedback> getAllFeedback() {
        List<Feedback> feedbackList = feedbackRepository.findAll();
        if (feedbackList.isEmpty()) {
            throw new ResourceNotFoundException("No feedback records found");
        }
        return feedbackList;
    }

    public List<Feedback> getFeedbackByRequestId(String requestId) {
        if (!feedbackRepository.existsByRequestId(requestId)) {
            throw new ResourceNotFoundException("Feedback", "requestId", requestId);
        }
        return feedbackRepository.findByRequestId(requestId);
    }

    public double getAverageRating() {
        Double avg = feedbackRepository.getAverageRating();
        if (avg == null) {
            throw new ResourceNotFoundException("No feedback available to calculate average rating");
        }
        return avg;
    }

    public Double getAverageRatingByRequestId(String requestId) {
        if (!feedbackRepository.existsByRequestId(requestId)) {
            throw new ResourceNotFoundException("Feedback", "requestId", requestId);
        }
        return feedbackRepository.getAverageRatingByRequestId(requestId);
    }
}
