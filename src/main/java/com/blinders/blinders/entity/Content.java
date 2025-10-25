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
@Table(name = "contents")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Content {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "content_id")
    private Long contentId;
    
    @Column(name = "title", nullable = false, length = 200)
    private String title;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "estimated_time", nullable = false)
    private Integer estimatedTime; // Estimated time in minutes
    
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 50)
    private ContentType type; // e.g., LESSON, EXERCISE, QUIZ, AUDIO_LESSON
    
    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty_level", nullable = false, length = 20)
    private DifficultyLevel difficultyLevel; // BEGINNER, INTERMEDIATE, ADVANCED
    
    @Column(name = "content_text", columnDefinition = "LONGTEXT")
    private String contentText; // Main content text
    
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true; // Whether content is active/available
    
    @Column(name = "order_index")
    private Integer orderIndex; // Order within roadmap
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Many-to-Many relationship with AudioResource
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "voice_resources",
        joinColumns = @JoinColumn(name = "content_id"),
        inverseJoinColumns = @JoinColumn(name = "audio_id")
    )
    private List<AudioResource> audioResources;
    
    // Many-to-One relationship with Roadmap
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "roadmap_id")
    private Roadmap roadmap;
    
    // Enum for Content Type
    public enum ContentType {
        LESSON, EXERCISE, QUIZ, AUDIO_LESSON, GRAMMAR, VOCABULARY, PRONUNCIATION, CONVERSATION
    }
    
    // Enum for Difficulty Level
    public enum DifficultyLevel {
        BEGINNER, INTERMEDIATE, ADVANCED
    }
}
