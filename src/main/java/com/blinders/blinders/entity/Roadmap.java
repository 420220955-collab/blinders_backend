package com.blinders.blinders.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "roadmaps")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Roadmap {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roadmap_id")
    private Long roadmapId;
    
    @Column(name = "title", nullable = false, length = 200)
    private String title;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "goal", columnDefinition = "TEXT")
    private String goal; // Learning goal for this roadmap
    
    @Column(name = "start_date")
    private LocalDate startDate;
    
    @Column(name = "end_date")
    private LocalDate endDate;
    
    @Column(name = "progress", nullable = false)
    private Double progress = 0.0; // Progress percentage (0-100)
    
    @Enumerated(EnumType.STRING)
    @Column(name = "current_level", nullable = false, length = 20)
    private Level currentLevel = Level.BEGINNER;
    
    @Column(name = "estimated_duration") // Estimated duration in days
    private Integer estimatedDuration;
    
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty_level", nullable = false, length = 20)
    private DifficultyLevel difficultyLevel;
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // One-to-Many relationship with Content
    @OneToMany(mappedBy = "roadmap", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @OrderBy("orderIndex ASC")
    private List<Content> contents;
    
    // One-to-Many relationship with LearningPlan
    @OneToMany(mappedBy = "roadmap", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LearningPlan> learningPlans;
    
    // Enum for Level
    public enum Level {
        BEGINNER, INTERMEDIATE, ADVANCED, EXPERT
    }
    
    // Enum for Difficulty Level
    public enum DifficultyLevel {
        EASY, MEDIUM, HARD
    }
}
