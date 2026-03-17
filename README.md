# Quiz Platform

A web-based quiz platform built with Java Spring Boot featuring user roles, timed quizzes, auto-grading, and analytics.

## Features

- **User Roles**: Student, Instructor, Admin
- **Multiple Question Types**: Multiple choice, True/False, Short answer
- **Timed Quizzes**: Configurable time limits per quiz
- **Auto-Grading**: Instant scoring with feedback
- **Results History**: Track all quiz attempts
- **Analytics**: Performance metrics and statistics

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Security + JWT
- Spring Data JPA
- H2 Database (dev) / PostgreSQL (prod)
- Maven
- RESTful API

## Quick Start

### Option 1: Using Maven Wrapper (No Maven installation needed)

```bash
# Windows - Set JAVA_HOME and run
$env:JAVA_HOME="C:\Program Files\Java\jdk-20"
.\mvnw.cmd spring-boot:run
```

### Option 2: If you have Maven installed

```bash
mvn spring-boot:run
```

Application runs on `http://localhost:8080`

**Note:** First run will take a few minutes to download dependencies.

## Default Users

**Admin**
- Email: admin@quiz.com
- Password: admin123

**Instructor**
- Email: instructor@quiz.com
- Password: instructor123

**Student**
- Email: student@quiz.com
- Password: student123

## API Documentation

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token

### Quizzes (Instructor/Admin)
- `GET /api/quizzes` - List all quizzes
- `POST /api/quizzes` - Create quiz
- `GET /api/quizzes/{id}` - Get quiz details
- `PUT /api/quizzes/{id}` - Update quiz
- `DELETE /api/quizzes/{id}` - Delete quiz

### Quiz Attempts (Student)
- `POST /api/attempts/start/{quizId}` - Start quiz attempt
- `POST /api/attempts/{id}/submit` - Submit answers
- `GET /api/attempts/{id}/results` - Get attempt results
- `GET /api/attempts/history` - Get user's attempt history

### Analytics
- `GET /api/analytics/quiz/{id}` - Quiz statistics
- `GET /api/analytics/user/{id}` - User performance

## Project Structure

```
src/main/java/com/quiz/
├── config/          # Security & app configuration
├── controller/      # REST controllers
├── dto/            # Data transfer objects
├── entity/         # JPA entities
├── repository/     # Data repositories
├── service/        # Business logic
└── security/       # JWT & authentication
```

## Database Schema

- **users**: User accounts with roles
- **quizzes**: Quiz metadata
- **questions**: Quiz questions with answers
- **attempts**: Quiz attempt records
- **answers**: Student answers per attempt

## License

MIT
