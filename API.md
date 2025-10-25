# API Documentation

This document describes the REST API endpoints for the Blinders English Course Application.

## Base URL

```
http://localhost:8080/api
```

## Authentication

All API endpoints require authentication. Include the JWT token in the Authorization header:

```
Authorization: Bearer <your-jwt-token>
```

## Response Format

All API responses follow this format:

```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": { ... },
  "timestamp": "2024-01-01T12:00:00Z"
}
```

## Error Format

Error responses follow this format:

```json
{
  "success": false,
  "message": "Error description",
  "error": "ERROR_CODE",
  "timestamp": "2024-01-01T12:00:00Z"
}
```

## User Management

### Register User

```http
POST /api/users/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "securePassword123",
  "accessibilityConfig": "{\"voiceSpeed\": 1.0, \"highContrast\": false}"
}
```

**Response:**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "userId": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "accessibilityConfig": "{\"voiceSpeed\": 1.0, \"highContrast\": false}",
    "createdAt": "2024-01-01T12:00:00Z"
  }
}
```

### Login User

```http
POST /api/users/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "securePassword123"
}
```

**Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "user": {
      "userId": 1,
      "name": "John Doe",
      "email": "john@example.com"
    }
  }
}
```

### Get User Profile

```http
GET /api/users/profile
Authorization: Bearer <token>
```

**Response:**
```json
{
  "success": true,
  "message": "User profile retrieved successfully",
  "data": {
    "userId": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "accessibilityConfig": "{\"voiceSpeed\": 1.0, \"highContrast\": false}",
    "createdAt": "2024-01-01T12:00:00Z",
    "updatedAt": "2024-01-01T12:00:00Z"
  }
}
```

## Accessibility Settings

### Get User Accessibility Settings

```http
GET /api/accessibility/settings
Authorization: Bearer <token>
```

**Response:**
```json
{
  "success": true,
  "message": "Accessibility settings retrieved successfully",
  "data": {
    "settingsId": 1,
    "fontSize": 16,
    "colorScheme": "default",
    "keyboardNavigation": true,
    "voiceCommands": true,
    "audioFeedback": true,
    "hapticFeedback": false,
    "reducedMotion": false,
    "screenMagnification": false,
    "speechRate": 1.0,
    "pitch": 1.0
  }
}
```

### Update Accessibility Settings

```http
PUT /api/accessibility/settings
Authorization: Bearer <token>
Content-Type: application/json

{
  "fontSize": 18,
  "colorScheme": "high_contrast",
  "voiceCommands": true,
  "speechRate": 1.2
}
```

## Content Management

### Get All Content

```http
GET /api/content
Authorization: Bearer <token>
```

**Query Parameters:**
- `type` - Filter by content type (LESSON, EXERCISE, QUIZ, etc.)
- `difficulty` - Filter by difficulty level (BEGINNER, INTERMEDIATE, ADVANCED)
- `roadmapId` - Filter by roadmap ID
- `page` - Page number (default: 0)
- `size` - Page size (default: 20)

**Response:**
```json
{
  "success": true,
  "message": "Content retrieved successfully",
  "data": {
    "content": [
      {
        "contentId": 1,
        "title": "Basic English Greetings",
        "description": "Learn common English greetings",
        "estimatedTime": 15,
        "type": "LESSON",
        "difficultyLevel": "BEGINNER",
        "contentText": "Hello, how are you?",
        "isActive": true,
        "orderIndex": 1,
        "audioResources": [
          {
            "audioId": 1,
            "title": "Greetings Audio",
            "duration": 120,
            "voiceType": "female"
          }
        ]
      }
    ],
    "totalElements": 50,
    "totalPages": 3,
    "currentPage": 0,
    "pageSize": 20
  }
}
```

### Get Content by ID

```http
GET /api/content/{contentId}
Authorization: Bearer <token>
```

**Response:**
```json
{
  "success": true,
  "message": "Content retrieved successfully",
  "data": {
    "contentId": 1,
    "title": "Basic English Greetings",
    "description": "Learn common English greetings",
    "estimatedTime": 15,
    "type": "LESSON",
    "difficultyLevel": "BEGINNER",
    "contentText": "Hello, how are you?",
    "isActive": true,
    "orderIndex": 1,
    "audioResources": [
      {
        "audioId": 1,
        "title": "Greetings Audio",
        "duration": 120,
        "voiceType": "female",
        "filePath": "/audio/greetings.mp3"
      }
    ],
    "roadmap": {
      "roadmapId": 1,
      "title": "Beginner English Course"
    }
  }
}
```

## Roadmap Management

### Get All Roadmaps

```http
GET /api/roadmaps
Authorization: Bearer <token>
```

**Response:**
```json
{
  "success": true,
  "message": "Roadmaps retrieved successfully",
  "data": [
    {
      "roadmapId": 1,
      "title": "Beginner English Course",
      "description": "Complete beginner course for English learning",
      "goal": "Master basic English conversation",
      "startDate": "2024-01-01",
      "endDate": "2024-06-01",
      "progress": 0.0,
      "currentLevel": "BEGINNER",
      "estimatedDuration": 180,
      "isActive": true,
      "difficultyLevel": "EASY"
    }
  ]
}
```

### Get Roadmap by ID

```http
GET /api/roadmaps/{roadmapId}
Authorization: Bearer <token>
```

**Response:**
```json
{
  "success": true,
  "message": "Roadmap retrieved successfully",
  "data": {
    "roadmapId": 1,
    "title": "Beginner English Course",
    "description": "Complete beginner course for English learning",
    "goal": "Master basic English conversation",
    "startDate": "2024-01-01",
    "endDate": "2024-06-01",
    "progress": 0.0,
    "currentLevel": "BEGINNER",
    "estimatedDuration": 180,
    "isActive": true,
    "difficultyLevel": "EASY",
    "contents": [
      {
        "contentId": 1,
        "title": "Basic English Greetings",
        "orderIndex": 1,
        "estimatedTime": 15
      }
    ]
  }
}
```

## Assessment Management

### Get All Assessments

```http
GET /api/assessments
Authorization: Bearer <token>
```

**Query Parameters:**
- `testType` - Filter by test type (LISTENING, SPEAKING, READING, etc.)
- `difficulty` - Filter by difficulty level
- `isActive` - Filter by active status

**Response:**
```json
{
  "success": true,
  "message": "Assessments retrieved successfully",
  "data": [
    {
      "assessmentId": 1,
      "testType": "LISTENING",
      "title": "Basic Listening Test",
      "description": "Test your listening skills",
      "totalQuestions": 10,
      "timeLimit": 30,
      "passingScore": 70,
      "isActive": true,
      "difficultyLevel": "BEGINNER"
    }
  ]
}
```

### Take Assessment

```http
POST /api/assessments/{assessmentId}/take
Authorization: Bearer <token>
Content-Type: application/json

{
  "answers": [
    {
      "questionId": 1,
      "answer": "A"
    },
    {
      "questionId": 2,
      "answer": "B"
    }
  ],
  "timeTaken": 25
}
```

**Response:**
```json
{
  "success": true,
  "message": "Assessment completed successfully",
  "data": {
    "userAssessmentId": 1,
    "skillScore": 8,
    "totalScore": 10,
    "percentage": 80.0,
    "isPassed": true,
    "timeTaken": 25,
    "attemptNumber": 1,
    "completedAt": "2024-01-01T12:00:00Z"
  }
}
```

## Learning Plan Management

### Create Learning Plan

```http
POST /api/learning-plans
Authorization: Bearer <token>
Content-Type: application/json

{
  "roadmapId": 1,
  "startDate": "2024-01-01",
  "endDate": "2024-06-01",
  "dailyGoalMinutes": 30,
  "weeklyGoalHours": 3
}
```

**Response:**
```json
{
  "success": true,
  "message": "Learning plan created successfully",
  "data": {
    "learningPlanId": 1,
    "roadmapId": 1,
    "startDate": "2024-01-01",
    "endDate": "2024-06-01",
    "progress": 0.0,
    "status": "ACTIVE",
    "dailyGoalMinutes": 30,
    "weeklyGoalHours": 3,
    "currentStreak": 0,
    "longestStreak": 0,
    "totalLearningTime": 0,
    "isPersonalized": false
  }
}
```

### Get User Learning Plans

```http
GET /api/learning-plans
Authorization: Bearer <token>
```

**Response:**
```json
{
  "success": true,
  "message": "Learning plans retrieved successfully",
  "data": [
    {
      "learningPlanId": 1,
      "roadmapId": 1,
      "roadmap": {
        "title": "Beginner English Course"
      },
      "startDate": "2024-01-01",
      "endDate": "2024-06-01",
      "progress": 25.0,
      "status": "ACTIVE",
      "dailyGoalMinutes": 30,
      "weeklyGoalHours": 3,
      "currentStreak": 5,
      "longestStreak": 10,
      "totalLearningTime": 450,
      "lastActivityDate": "2024-01-15"
    }
  ]
}
```

## Feedback Management

### Submit Feedback

```http
POST /api/feedback
Authorization: Bearer <token>
Content-Type: application/json

{
  "feedbackText": "The course is very helpful for learning English",
  "feedbackType": "COURSE_FEEDBACK",
  "rating": "EXCELLENT",
  "isAnonymous": false,
  "isPublic": true
}
```

**Response:**
```json
{
  "success": true,
  "message": "Feedback submitted successfully",
  "data": {
    "feedbackId": 1,
    "feedbackText": "The course is very helpful for learning English",
    "feedbackType": "COURSE_FEEDBACK",
    "rating": "EXCELLENT",
    "isAnonymous": false,
    "isPublic": true,
    "isResolved": false,
    "createdAt": "2024-01-01T12:00:00Z"
  }
}
```

### Get User Feedback

```http
GET /api/feedback
Authorization: Bearer <token>
```

**Response:**
```json
{
  "success": true,
  "message": "Feedback retrieved successfully",
  "data": [
    {
      "feedbackId": 1,
      "feedbackText": "The course is very helpful for learning English",
      "feedbackType": "COURSE_FEEDBACK",
      "rating": "EXCELLENT",
      "isAnonymous": false,
      "isPublic": true,
      "isResolved": false,
      "createdAt": "2024-01-01T12:00:00Z"
    }
  ]
}
```

## Audio Resources

### Get Audio Resource

```http
GET /api/audio/{audioId}
Authorization: Bearer <token>
```

**Response:**
```json
{
  "success": true,
  "message": "Audio resource retrieved successfully",
  "data": {
    "audioId": 1,
    "title": "Greetings Audio",
    "description": "Audio for basic English greetings",
    "duration": 120,
    "filePath": "/audio/greetings.mp3",
    "voiceType": "female",
    "createdAt": "2024-01-01T12:00:00Z"
  }
}
```

### Stream Audio

```http
GET /api/audio/{audioId}/stream
Authorization: Bearer <token>
```

**Response:**
```
Content-Type: audio/mpeg
Content-Length: 1234567

[Audio file content]
```

## Error Codes

| Code | Description |
|------|-------------|
| 400 | Bad Request |
| 401 | Unauthorized |
| 403 | Forbidden |
| 404 | Not Found |
| 409 | Conflict |
| 422 | Unprocessable Entity |
| 500 | Internal Server Error |

## Rate Limiting

API requests are rate limited to prevent abuse:

- **Authentication endpoints**: 5 requests per minute
- **General endpoints**: 100 requests per minute
- **File upload endpoints**: 10 requests per minute

Rate limit headers are included in responses:

```
X-RateLimit-Limit: 100
X-RateLimit-Remaining: 95
X-RateLimit-Reset: 1640995200
```

## Pagination

List endpoints support pagination:

```
GET /api/content?page=0&size=20&sort=title,asc
```

**Response:**
```json
{
  "success": true,
  "message": "Content retrieved successfully",
  "data": {
    "content": [...],
    "totalElements": 100,
    "totalPages": 5,
    "currentPage": 0,
    "pageSize": 20,
    "first": true,
    "last": false
  }
}
```

## WebSocket Support

Real-time features are available via WebSocket:

```
ws://localhost:8080/ws
```

**Events:**
- `user.progress` - Learning progress updates
- `assessment.completed` - Assessment completion notifications
- `content.available` - New content availability

## SDKs and Libraries

Official SDKs are available for:

- **JavaScript/TypeScript**: `npm install blinders-api-client`
- **Java**: Available in Maven Central
- **Python**: `pip install blinders-api-client`
- **C#**: Available in NuGet

## Support

For API support:

- **Documentation**: [API Documentation](https://docs.blinders-app.com)
- **Issues**: [GitHub Issues](https://github.com/your-username/blinders/issues)
- **Email**: [api-support@blinders-app.com](mailto:api-support@blinders-app.com)
- **Support**: [SUPPORT.md](SUPPORT.md) for comprehensive support information
