package org.civicconnect.repository;

import org.civicconnect.entity.SatisfactionMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SatisfactionMetricRepository extends JpaRepository<SatisfactionMetric, String> {

    // Find all metrics for a specific department
    List<SatisfactionMetric> findByDepartmentId(String departmentId);

    // Find all metrics by status
    List<SatisfactionMetric> findByStatus(String status);

    // Get average score for a specific department
    @Query("SELECT AVG(m.score) FROM SatisfactionMetric m WHERE m.departmentId = :departmentId")
    Double getAverageScoreByDepartment(@Param("departmentId") String departmentId);

    // Check if any metric exists for a department
    boolean existsByDepartmentId(String departmentId);
}
