package com.blinders.blinders.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "learning_plans")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LearningPlan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "learning_plan_id")
    private Long learningPlanId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "roadmap_id", nullable = false)
    private Roadmap roadmap;
    
    @Column(name = "start_date")
    private LocalDate startDate;
    
    @Column(name = "end_date")
    private LocalDate endDate;
    
    @Column(name = "progress", nullable = false)
    private Double progress = 0.0; // Progress percentage (0-100)
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private Status status = Status.ACTIVE;
    
    @Column(name = "daily_goal_minutes")
    private Integer dailyGoalMinutes; // Daily learning goal in minutes
    
    @Column(name = "weekly_goal_hours")
    private Integer weeklyGoalHours; // Weekly learning goal in hours
    
    @Column(name = "current_streak")
    private Integer currentStreak = 0; // Current learning streak in days
    
    @Column(name = "longest_streak")
    private Integer longestStreak = 0; // Longest learning streak in days
    
    @Column(name = "total_learning_time") // Total learning time in minutes
    private Integer totalLearningTime = 0;
    
    @Column(name = "last_activity_date")
    private LocalDate lastActivityDate;
    
    @Column(name = "is_personalized", nullable = false)
    private Boolean isPersonalized = false; // Whether plan is customized for user
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Enum for Status
    public enum Status {
        ACTIVE, PAUSED, COMPLETED, CANCELLED
    }
}
