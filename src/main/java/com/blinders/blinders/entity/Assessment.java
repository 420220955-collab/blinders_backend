package com.blinders.blinders.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "assessments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Assessment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assessment_id")
    private Long assessmentId;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "test_type", nullable = false, length = 50)
    private TestType testType; // e.g., LISTENING, SPEAKING, READING, WRITING, GRAMMAR
    
    @Column(name = "title", nullable = false, length = 200)
    private String title;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "total_questions")
    private Integer totalQuestions;
    
    @Column(name = "time_limit") // Time limit in minutes
    private Integer timeLimit;
    
    @Column(name = "passing_score", nullable = false)
    private Integer passingScore = 70; // Passing score percentage
    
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
    
    // Many-to-Many relationship with User
    @ManyToMany(mappedBy = "assessments", fetch = FetchType.LAZY)
    private List<User> users;
    
    // One-to-Many relationship with UserAssessment (for tracking scores)
    @OneToMany(mappedBy = "assessment", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<UserAssessment> userAssessments;
    
    // Enum for Test Type
    public enum TestType {
        LISTENING, SPEAKING, READING, WRITING, GRAMMAR, VOCABULARY, PRONUNCIATION, CONVERSATION
    }
    
    // Enum for Difficulty Level
    public enum DifficultyLevel {
        BEGINNER, INTERMEDIATE, ADVANCED
    }
}
