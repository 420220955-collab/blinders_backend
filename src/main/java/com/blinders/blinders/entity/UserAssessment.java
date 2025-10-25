package com.blinders.blinders.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_assessments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserAssessment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_assessment_id")
    private Long userAssessmentId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assessment_id", nullable = false)
    private Assessment assessment;
    
    @Column(name = "skill_score", nullable = false)
    private Integer skillScore; // Score achieved by user
    
    @Column(name = "total_score", nullable = false)
    private Integer totalScore; // Total possible score
    
    @Column(name = "percentage", nullable = false)
    private Double percentage; // Calculated percentage
    
    @Column(name = "is_passed", nullable = false)
    private Boolean isPassed; // Whether user passed the assessment
    
    @Column(name = "time_taken") // Time taken in minutes
    private Integer timeTaken;
    
    @Column(name = "attempt_number", nullable = false)
    private Integer attemptNumber = 1; // Number of attempts
    
    @CreationTimestamp
    @Column(name = "completed_at", updatable = false)
    private LocalDateTime completedAt;
    
    @PrePersist
    @PreUpdate
    public void calculatePercentageAndPassed() {
        if (totalScore != null && totalScore > 0) {
            this.percentage = (double) skillScore / totalScore * 100;
            this.isPassed = percentage >= assessment.getPassingScore();
        }
    }
}
