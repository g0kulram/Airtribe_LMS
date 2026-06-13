# LearnTrack: Student & Course Management System

LearnTrack is a console-based Student and Course Management System built with Core Java. It provides a clean, modular command-line interface for administrators to seamlessly manage students, course structures, and academic enrollments without relying on external databases or advanced enterprise frameworks.

The project demonstrates fundamental Object-Oriented Programming (OOP) principles such as encapsulation, inheritance, and polymorphism, along with robust exception handling and in-memory collections.

---

## 🏗️ System Architecture & Class Diagram

The application strictly follows a Layered Architecture (UI $\rightarrow$ Service $\rightarrow$ Repository). Below is the Class Diagram representing the entity relationships, inheritance hierarchies, and dependencies across the application.

```mermaid
classDiagram
    Entities & Inheritance
    class Person {
        -String id
        -String name
        -String email
        +getDetails() String
    }
    
    class Student {
        -String department
        +getDetails() String
    }
    Person <-- Student : Extends

    class Course {
        -String courseId
        -String courseName
        -int durationWeeks
    }

    class EnrollmentStatus {
        ENROLLED
        COMPLETED
        DROPPED
    }

    class Enrollment {
        -String enrollmentId
        -Student student
        -Course course
        -EnrollmentStatus status
    }
    Enrollment "1" *-- "1" Student : contains
    Enrollment "1" *-- "1" Course : contains
    Enrollment "1" *-- "1" EnrollmentStatus : uses

    %% Repositories (Data Layer)
    class StudentRepository {
        -List~Student~ students
        +save(Student)
        +findById(String) Student
    }
    StudentRepository o-- Student : aggregates

    class CourseRepository {
        -List~Course~ courses
        +save(Course)
        +findById(String) Course
    }
    CourseRepository o-- Course : aggregates

    class EnrollmentRepository {
        -List~Enrollment~ enrollments
        +save(Enrollment)
        +findById(String) Enrollment
    }
    EnrollmentRepository o-- Enrollment : aggregates

    %% Services (Business Logic Layer)
    class StudentService {
        -StudentRepository studentRepository
    }
    StudentService --> StudentRepository : injects

    class CourseService {
        -CourseRepository courseRepository
    }
    CourseService --> CourseRepository : injects

    class EnrollmentService {
        -EnrollmentRepository enrollmentRepository
        -StudentRepository studentRepository
        -CourseRepository courseRepository
    }
    EnrollmentService --> EnrollmentRepository : injects
    EnrollmentService --> StudentRepository : injects
    EnrollmentService --> CourseRepository : injects

    %% UI / Main Entry
    class Main {
        -StudentService studentService
        -CourseService courseService
        -EnrollmentService enrollmentService
        +main(String[] args)
    }
    Main --> StudentService : calls
    Main --> CourseService : calls
    Main --> EnrollmentService : calls