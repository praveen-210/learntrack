# LearnTrack – Student & Course Management System

A console-based **Student & Course Management System** written in **Core Java**.
An admin can manage **students**, **courses** and **enrollments** from a simple text menu.
All data is kept in memory (`ArrayList`), so it resets every time the program stops.

The project practises Java basics, classes and objects, constructors, `static` vs instance members,
encapsulation, inheritance, polymorphism, `ArrayList`, and basic exception handling.

## Features

| Area | What you can do |
|------|-----------------|
| Students | Add, view all, search by ID, search by name/email, update, deactivate (soft delete) |
| Courses | Add, view all, activate, deactivate |
| Enrollments | Enroll a student in a course, view a student's enrollments, view all, mark completed, mark cancelled |
| Extras | A small polymorphism demo (menu option 4) |

Rules the program enforces:

- Names, batch and course name cannot be empty; email is optional but must look like an email if given.
- Course duration must be greater than zero.
- Only **active** students can enrol, and only in **active** courses.
- A student cannot be enrolled twice in the same course while the first enrollment is still `ACTIVE`.
- Only an `ACTIVE` enrollment can be marked `COMPLETED` or `CANCELLED`.
- Wrong menu options, non-numeric input and unknown IDs show a message instead of crashing.

## Project structure

```
learntrack/
├── README.md
├── .gitignore
├── docs/
│   ├── Setup_Instructions.md
│   ├── JVM_Basics.md
│   └── Design_Notes.md
└── src/com/airtribe/learntrack/
    ├── entity/      Person, Student, Trainer, Course, Enrollment, EnrollmentStatus
    ├── service/     StudentService, CourseService, EnrollmentService
    ├── ui/          Main (menu-driven console)
    ├── exception/   EntityNotFoundException, InvalidInputException
    └── util/        IdGenerator, InputValidator
```

## How to compile and run

You need a JDK (Java 8 or newer) installed. Check with `java -version` and `javac -version`.
Run all commands from the project root (the folder that contains `src/`).

**Linux / macOS / Git Bash**

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.ui.Main
```

**Windows (Command Prompt)**

```bat
mkdir out
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
java -cp out com.airtribe.learntrack.ui.Main
```

**Windows (PowerShell)**

```powershell
mkdir out
javac -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out com.airtribe.learntrack.ui.Main
```

**In an IDE (IntelliJ / Eclipse / VS Code):** open the folder, mark `src` as the sources root,
and run `com.airtribe.learntrack.ui.Main`.

## Sample run

```
=====================================
   LearnTrack - Student & Course Manager
=====================================

--- MAIN MENU ---
1. Student management
2. Course management
3. Enrollment management
4. Polymorphism demo (people directory)
0. Exit
Choose an option: 1
...
Choose an option: 1
First name: Asha
Last name: Menon
Email (press Enter to skip): asha@mail.com
Batch (e.g. 2026-A): 2026-A
  Student added: [ID 1] Asha Menon | Email: asha@mail.com | Batch: 2026-A | ACTIVE
```

Example of graceful error handling:

```
Choose an option: abc
  ! Menu option must be a whole number, but you entered 'abc'.
  ! Invalid option. Please choose a number from the menu.

Student ID: 99
  ! Student with ID 99 was not found.

  ! Student 1 is already enrolled in course 1.
```

## Class diagram

```mermaid
classDiagram
    direction LR

    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getFullName() String
        +getDisplayName() String
    }
    class Student {
        -String batch
        -boolean active
        +getDisplayName() String
    }
    class Trainer {
        -String expertise
        +getDisplayName() String
    }
    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }
    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
    }
    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    class StudentService {
        -ArrayList~Student~ students
        +addStudent(...) Student
        +findStudentById(int) Student
        +searchStudents(String) List
        +listStudents() List
        +updateStudent(...) Student
        +deactivateStudent(int)
        +removeStudent(int)
    }
    class CourseService {
        -ArrayList~Course~ courses
        +addCourse(...) Course
        +findCourseById(int) Course
        +listCourses() List
        +activateCourse(int)
        +deactivateCourse(int)
    }
    class EnrollmentService {
        -ArrayList~Enrollment~ enrollments
        +enroll(int, int) Enrollment
        +getEnrollmentsForStudent(int) List
        +markCompleted(int)
        +markCancelled(int)
    }

    class IdGenerator {
        -int studentIdCounter$
        -int courseIdCounter$
        -int enrollmentIdCounter$
        +getNextStudentId() int$
        +getNextCourseId() int$
        +getNextEnrollmentId() int$
    }
    class InputValidator {
        +requireNonBlank(String, String) String$
        +isValidEmail(String) boolean$
        +parseInt(String, String) int$
    }
    class EntityNotFoundException
    class InvalidInputException
    class Main {
        +main(args)$
    }

    Person <|-- Student
    Person <|-- Trainer
    Enrollment --> EnrollmentStatus
    Enrollment ..> Student : refers to by studentId
    Enrollment ..> Course : refers to by courseId

    StudentService o-- Student
    CourseService o-- Course
    EnrollmentService o-- Enrollment
    EnrollmentService --> StudentService : uses
    EnrollmentService --> CourseService : uses

    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator
    StudentService ..> InputValidator
    CourseService ..> InputValidator

    StudentService ..> EntityNotFoundException : throws
    StudentService ..> InvalidInputException : throws
    EnrollmentService ..> EntityNotFoundException : throws
    EnrollmentService ..> InvalidInputException : throws

    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
```

How to read it: `Student` and `Trainer` **inherit** from `Person`. Each service **owns** an `ArrayList` of its
entity. `EnrollmentService` **uses** the other two services to check that a student and a course exist before
it creates an `Enrollment`. `Main` only talks to the services.

## Documentation

- [`docs/Setup_Instructions.md`](docs/Setup_Instructions.md) – JDK setup and Hello World
- [`docs/JVM_Basics.md`](docs/JVM_Basics.md) – JDK vs JRE vs JVM, bytecode, "write once, run anywhere"
- [`docs/Design_Notes.md`](docs/Design_Notes.md) – why `ArrayList`, where `static` and inheritance are used

## Possible future improvements

Save data to a file or database, add a `Trainer` management menu, and replace the `ArrayList` searches with
a `HashMap` keyed by ID once collections are covered in more depth.
