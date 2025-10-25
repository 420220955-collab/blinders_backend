-- Create database for Blinders English Course Application
CREATE DATABASE IF NOT EXISTS blinders_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Use the database
USE blinders_db;

-- Create tables (these will be automatically created by Hibernate, but this is for reference)

-- Users table
CREATE TABLE IF NOT EXISTS users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    accessibility_config TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Blind Access Modules table
CREATE TABLE IF NOT EXISTS blind_access_modules (
    access_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    voice_speed DOUBLE NOT NULL DEFAULT 1.0,
    voice_guidance BOOLEAN NOT NULL DEFAULT TRUE,
    text_to_speech BOOLEAN NOT NULL DEFAULT TRUE,
    high_contrast BOOLEAN NOT NULL DEFAULT FALSE,
    screen_reader BOOLEAN NOT NULL DEFAULT TRUE,
    braille_support BOOLEAN NOT NULL DEFAULT FALSE,
    audio_descriptions BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Accessibility Settings table
CREATE TABLE IF NOT EXISTS accessibility_settings (
    settings_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    font_size INT NOT NULL DEFAULT 16,
    color_scheme VARCHAR(50) DEFAULT 'default',
    keyboard_navigation BOOLEAN NOT NULL DEFAULT TRUE,
    voice_commands BOOLEAN NOT NULL DEFAULT TRUE,
    audio_feedback BOOLEAN NOT NULL DEFAULT TRUE,
    haptic_feedback BOOLEAN NOT NULL DEFAULT FALSE,
    reduced_motion BOOLEAN NOT NULL DEFAULT FALSE,
    screen_magnification BOOLEAN NOT NULL DEFAULT FALSE,
    speech_rate DOUBLE NOT NULL DEFAULT 1.0,
    pitch DOUBLE NOT NULL DEFAULT 1.0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Audio Resources table
CREATE TABLE IF NOT EXISTS audio_resources (
    audio_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    duration INT NOT NULL,
    file_path VARCHAR(500) NOT NULL,
    voice_type VARCHAR(50),
    title VARCHAR(200),
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Roadmaps table
CREATE TABLE IF NOT EXISTS roadmaps (
    roadmap_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    goal TEXT,
    start_date DATE,
    end_date DATE,
    progress DOUBLE NOT NULL DEFAULT 0.0,
    current_level ENUM('BEGINNER', 'INTERMEDIATE', 'ADVANCED', 'EXPERT') NOT NULL DEFAULT 'BEGINNER',
    estimated_duration INT,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    difficulty_level ENUM('EASY', 'MEDIUM', 'HARD') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Contents table
CREATE TABLE IF NOT EXISTS contents (
    content_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    estimated_time INT NOT NULL,
    type ENUM('LESSON', 'EXERCISE', 'QUIZ', 'AUDIO_LESSON', 'GRAMMAR', 'VOCABULARY', 'PRONUNCIATION', 'CONVERSATION') NOT NULL,
    difficulty_level ENUM('BEGINNER', 'INTERMEDIATE', 'ADVANCED') NOT NULL,
    content_text LONGTEXT,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    order_index INT,
    roadmap_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (roadmap_id) REFERENCES roadmaps(roadmap_id) ON DELETE SET NULL
);

-- Voice Resources junction table
CREATE TABLE IF NOT EXISTS voice_resources (
    content_id BIGINT NOT NULL,
    audio_id BIGINT NOT NULL,
    PRIMARY KEY (content_id, audio_id),
    FOREIGN KEY (content_id) REFERENCES contents(content_id) ON DELETE CASCADE,
    FOREIGN KEY (audio_id) REFERENCES audio_resources(audio_id) ON DELETE CASCADE
);

-- Assessments table
CREATE TABLE IF NOT EXISTS assessments (
    assessment_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    test_type ENUM('LISTENING', 'SPEAKING', 'READING', 'WRITING', 'GRAMMAR', 'VOCABULARY', 'PRONUNCIATION', 'CONVERSATION') NOT NULL,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    total_questions INT,
    time_limit INT,
    passing_score INT NOT NULL DEFAULT 70,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    difficulty_level ENUM('BEGINNER', 'INTERMEDIATE', 'ADVANCED') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- User Assessments table
CREATE TABLE IF NOT EXISTS user_assessments (
    user_assessment_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    assessment_id BIGINT NOT NULL,
    skill_score INT NOT NULL,
    total_score INT NOT NULL,
    percentage DOUBLE NOT NULL,
    is_passed BOOLEAN NOT NULL,
    time_taken INT,
    attempt_number INT NOT NULL DEFAULT 1,
    completed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (assessment_id) REFERENCES assessments(assessment_id) ON DELETE CASCADE
);

-- Feedbacks table
CREATE TABLE IF NOT EXISTS feedbacks (
    feedback_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    feedback_text TEXT NOT NULL,
    feedback_type ENUM('COURSE_FEEDBACK', 'CONTENT_FEEDBACK', 'TECHNICAL_ISSUE', 'ACCESSIBILITY_FEEDBACK', 'SUGGESTION', 'COMPLAINT', 'PRAISE', 'GENERAL') NOT NULL,
    rating ENUM('EXCELLENT', 'GOOD', 'AVERAGE', 'POOR', 'VERY_POOR'),
    is_anonymous BOOLEAN NOT NULL DEFAULT FALSE,
    is_public BOOLEAN NOT NULL DEFAULT TRUE,
    is_resolved BOOLEAN NOT NULL DEFAULT FALSE,
    admin_response TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Learning Plans table
CREATE TABLE IF NOT EXISTS learning_plans (
    learning_plan_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    roadmap_id BIGINT NOT NULL,
    start_date DATE,
    end_date DATE,
    progress DOUBLE NOT NULL DEFAULT 0.0,
    status ENUM('ACTIVE', 'PAUSED', 'COMPLETED', 'CANCELLED') NOT NULL DEFAULT 'ACTIVE',
    daily_goal_minutes INT,
    weekly_goal_hours INT,
    current_streak INT NOT NULL DEFAULT 0,
    longest_streak INT NOT NULL DEFAULT 0,
    total_learning_time INT NOT NULL DEFAULT 0,
    last_activity_date DATE,
    is_personalized BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (roadmap_id) REFERENCES roadmaps(roadmap_id) ON DELETE CASCADE
);

-- Add foreign key for users table to blind_access_modules
ALTER TABLE users ADD COLUMN IF NOT EXISTS blind_access_module_id BIGINT;
ALTER TABLE users ADD FOREIGN KEY (blind_access_module_id) REFERENCES blind_access_modules(access_id) ON DELETE SET NULL;

-- Create indexes for better performance
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_contents_roadmap_id ON contents(roadmap_id);
CREATE INDEX idx_contents_type ON contents(type);
CREATE INDEX idx_contents_difficulty_level ON contents(difficulty_level);
CREATE INDEX idx_user_assessments_user_id ON user_assessments(user_id);
CREATE INDEX idx_user_assessments_assessment_id ON user_assessments(assessment_id);
CREATE INDEX idx_feedbacks_user_id ON feedbacks(user_id);
CREATE INDEX idx_feedbacks_feedback_type ON feedbacks(feedback_type);
CREATE INDEX idx_learning_plans_user_id ON learning_plans(user_id);
CREATE INDEX idx_learning_plans_roadmap_id ON learning_plans(roadmap_id);
CREATE INDEX idx_learning_plans_status ON learning_plans(status);
