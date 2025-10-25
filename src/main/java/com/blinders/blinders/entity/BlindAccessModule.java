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
@Table(name = "blind_access_modules")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlindAccessModule {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "access_id")
    private Long accessId;
    
    @Column(name = "voice_speed", nullable = false)
    private Double voiceSpeed = 1.0; // Default speed multiplier
    
    @Column(name = "voice_guidance", nullable = false)
    private Boolean voiceGuidance = true; // Enable/disable voice guidance
    
    @Column(name = "text_to_speech", nullable = false)
    private Boolean textToSpeech = true; // Enable/disable TTS
    
    @Column(name = "high_contrast", nullable = false)
    private Boolean highContrast = false; // High contrast mode
    
    @Column(name = "screen_reader", nullable = false)
    private Boolean screenReader = true; // Screen reader compatibility
    
    @Column(name = "braille_support", nullable = false)
    private Boolean brailleSupport = false; // Braille display support
    
    @Column(name = "audio_descriptions", nullable = false)
    private Boolean audioDescriptions = true; // Audio descriptions for content
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // One-to-Many relationship with User
    @OneToMany(mappedBy = "blindAccessModule", fetch = FetchType.LAZY)
    private List<User> users;
}
