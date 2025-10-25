package com.blinders.blinders.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "accessibility_settings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccessibilitySettings {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "settings_id")
    private Long settingsId;
    
    @Column(name = "font_size", nullable = false)
    private Integer fontSize = 16; // Default font size
    
    @Column(name = "color_scheme", length = 50)
    private String colorScheme = "default"; // e.g., "high_contrast", "dark", "light"
    
    @Column(name = "keyboard_navigation", nullable = false)
    private Boolean keyboardNavigation = true; // Enable keyboard navigation
    
    @Column(name = "voice_commands", nullable = false)
    private Boolean voiceCommands = true; // Enable voice commands
    
    @Column(name = "audio_feedback", nullable = false)
    private Boolean audioFeedback = true; // Enable audio feedback for actions
    
    @Column(name = "haptic_feedback", nullable = false)
    private Boolean hapticFeedback = false; // Enable haptic feedback
    
    @Column(name = "reduced_motion", nullable = false)
    private Boolean reducedMotion = false; // Reduce animations and motion
    
    @Column(name = "screen_magnification", nullable = false)
    private Boolean screenMagnification = false; // Enable screen magnification
    
    @Column(name = "speech_rate", nullable = false)
    private Double speechRate = 1.0; // Speech rate multiplier
    
    @Column(name = "pitch", nullable = false)
    private Double pitch = 1.0; // Voice pitch adjustment
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // One-to-One relationship with User
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
