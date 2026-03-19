package org.civicconnect.service;

import org.civicconnect.entity.SatisfactionMetric;
import org.civicconnect.exception.ResourceNotFoundException;
import org.civicconnect.repository.SatisfactionMetricRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SatisfactionMetricService {

    private final SatisfactionMetricRepository metricRepository;

    public SatisfactionMetricService(SatisfactionMetricRepository metricRepository) {
        this.metricRepository = metricRepository;
    }

    public SatisfactionMetric saveMetric(SatisfactionMetric metric) {
        return metricRepository.save(metric);
    }

    public List<SatisfactionMetric> getAllMetrics() {
        List<SatisfactionMetric> metrics = metricRepository.findAll();
        if (metrics.isEmpty()) {
            throw new ResourceNotFoundException("No satisfaction metrics found");
        }
        return metrics;
    }

    public List<SatisfactionMetric> getMetricsByDepartment(String departmentId) {
        if (!metricRepository.existsByDepartmentId(departmentId)) {
            throw new ResourceNotFoundException("SatisfactionMetric", "departmentId", departmentId);
        }
        return metricRepository.findByDepartmentId(departmentId);
    }

    public List<SatisfactionMetric> getMetricsByStatus(String status) {
        List<SatisfactionMetric> metrics = metricRepository.findByStatus(status);
        if (metrics.isEmpty()) {
            throw new ResourceNotFoundException("No metrics found with status: " + status);
        }
        return metrics;
    }

    public Double getAverageScoreByDepartment(String departmentId) {
        if (!metricRepository.existsByDepartmentId(departmentId)) {
            throw new ResourceNotFoundException("SatisfactionMetric", "departmentId", departmentId);
        }
        return metricRepository.getAverageScoreByDepartment(departmentId);
    }
}
