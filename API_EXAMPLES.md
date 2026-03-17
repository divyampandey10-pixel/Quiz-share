# API Examples

## Authentication

### Register
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "newuser@quiz.com",
    "password": "password123",
    "name": "New User",
    "role": "STUDENT"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "instructor@quiz.com",
    "password": "instructor123"
  }'
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "userId": 2,
  "email": "instructor@quiz.com",
  "name": "Instructor User",
  "role": "INSTRUCTOR"
}
```

## Quizzes (Instructor/Admin)

### Create Quiz
```bash
curl -X POST http://localhost:8080/api/quizzes \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "title": "Java Basics Quiz",
    "description": "Test your Java knowledge",
    "timeLimit": 30,
    "questions": [
      {
        "questionText": "What is the size of int in Java?",
        "questionType": "MULTIPLE_CHOICE",
        "correctAnswer": "32 bits",
        "options": "[\"16 bits\", \"32 bits\", \"64 bits\", \"8 bits\"]",
        "points": 1,
        "orderNum": 1
      },
      {
        "questionText": "Java is platform independent",
        "questionType": "TRUE_FALSE",
        "correctAnswer": "true",
        "points": 1,
        "orderNum": 2
      },
      {
        "questionText": "What does JVM stand for?",
        "questionType": "SHORT_ANSWER",
        "correctAnswer": "Java Virtual Machine",
        "points": 2,
        "orderNum": 3
      }
    ]
  }'
```

### Get All Quizzes
```bash
curl -X GET http://localhost:8080/api/quizzes \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### Get Quiz by ID
```bash
curl -X GET http://localhost:8080/api/quizzes/1 \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### Update Quiz
```bash
curl -X PUT http://localhost:8080/api/quizzes/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "title": "Updated Java Quiz",
    "description": "Updated description",
    "timeLimit": 45,
    "questions": []
  }'
```

### Delete Quiz
```bash
curl -X DELETE http://localhost:8080/api/quizzes/1 \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## Quiz Attempts (Student)

### Start Quiz Attempt
```bash
curl -X POST http://localhost:8080/api/attempts/start/1 \
  -H "Authorization: Bearer YOUR_TOKEN"
```

Response:
```json
{
  "id": 1,
  "quiz": {...},
  "user": {...},
  "startedAt": "2024-01-15T10:30:00",
  "submittedAt": null,
  "score": null,
  "totalPoints": null
}
```

### Submit Answers
```bash
curl -X POST http://localhost:8080/api/attempts/1/submit \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "answers": [
      {
        "questionId": 1,
        "answerText": "32 bits"
      },
      {
        "questionId": 2,
        "answerText": "true"
      },
      {
        "questionId": 3,
        "answerText": "Java Virtual Machine"
      }
    ]
  }'
```

Response:
```json
{
  "id": 1,
  "score": 100.0,
  "totalPoints": 4,
  "submittedAt": "2024-01-15T10:45:00",
  "answers": [...]
}
```

### Get Attempt Results
```bash
curl -X GET http://localhost:8080/api/attempts/1/results \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### Get User History
```bash
curl -X GET http://localhost:8080/api/attempts/history \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## Analytics (Instructor/Admin)

### Quiz Analytics
```bash
curl -X GET http://localhost:8080/api/analytics/quiz/1 \
  -H "Authorization: Bearer YOUR_TOKEN"
```

Response:
```json
{
  "totalAttempts": 15,
  "averageScore": 78.5,
  "maxScore": 100.0,
  "minScore": 45.0
}
```

### User Analytics
```bash
curl -X GET http://localhost:8080/api/analytics/user/3 \
  -H "Authorization: Bearer YOUR_TOKEN"
```

Response:
```json
{
  "totalAttempts": 5,
  "averageScore": 82.0
}
```
