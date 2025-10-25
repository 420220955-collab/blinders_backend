package com.blinders.blinders.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "feedbacks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Feedback {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feedback_id")
    private Long feedbackId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "feedback_text", nullable = false, columnDefinition = "TEXT")
    private String feedbackText;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "feedback_type", nullable = false, length = 50)
    private FeedbackType feedbackType;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "rating", length = 20)
    private Rating rating; // User rating for the content/course
    
    @Column(name = "is_anonymous", nullable = false)
    private Boolean isAnonymous = false;
    
    @Column(name = "is_public", nullable = false)
    private Boolean isPublic = true; // Whether feedback is visible to other users
    
    @Column(name = "is_resolved", nullable = false)
    private Boolean isResolved = false; // Whether feedback has been addressed
    
    @Column(name = "admin_response", columnDefinition = "TEXT")
    private String adminResponse; // Response from admin/teacher
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Enum for Feedback Type
    public enum FeedbackType {
        COURSE_FEEDBACK, CONTENT_FEEDBACK, TECHNICAL_ISSUE, ACCESSIBILITY_FEEDBACK, 
        SUGGESTION, COMPLAINT, PRAISE, GENERAL
    }
    
    // Enum for Rating
    public enum Rating {
        EXCELLENT, GOOD, AVERAGE, POOR, VERY_POOR
    }
}
