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
    ├── Main.java        Application entry point
    ├── constants/       AppConstants, MenuOptions
    ├── entity/          Person, Student, Trainer, Course, Enrollment
    ├── enums/           EnrollmentStatus
    ├── exception/       EntityNotFoundException, InvalidInputException
    ├── repository/      StudentRepository, CourseRepository, EnrollmentRepository (in-memory storage)
    ├── service/         StudentService, CourseService, EnrollmentService (business logic)
    ├── ui/              ConsoleMenu (menus and console input)
    └── util/            IdGenerator, InputValidator
```

The code is split into layers: `Main` starts `ConsoleMenu` (UI), which calls the **services** (rules),
which use the **repositories** (storage) to keep **entities** in `ArrayList`s.

## How to compile and run

You need a JDK (Java 8 or newer) installed. Check with `java -version` and `javac -version`.
Run all commands from the project root (the folder that contains `src/`).

**Linux / macOS / Git Bash**

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.Main
```

**Windows (Command Prompt)**

```bat
mkdir out
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
java -cp out com.airtribe.learntrack.Main
```

**Windows (PowerShell)**

```powershell
mkdir out
javac -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out com.airtribe.learntrack.Main
```

**In an IDE (IntelliJ / Eclipse / VS Code):** open the folder, mark `src` as the sources root,
and run `com.airtribe.learntrack.Main`.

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

    class StudentRepository {
        -ArrayList~Student~ students
        +save(Student)
        +findById(int) Student
        +findAll() List
        +delete(Student) boolean
    }
    class CourseRepository {
        -ArrayList~Course~ courses
        +save(Course)
        +findById(int) Course
        +findAll() List
    }
    class EnrollmentRepository {
        -ArrayList~Enrollment~ enrollments
        +save(Enrollment)
        +findById(int) Enrollment
        +findAll() List
        +findByStudentId(int) List
    }

    class StudentService {
        +addStudent(...) Student
        +findStudentById(int) Student
        +searchStudents(String) List
        +listStudents() List
        +updateStudent(...) Student
        +deactivateStudent(int)
        +removeStudent(int)
    }
    class CourseService {
        +addCourse(...) Course
        +findCourseById(int) Course
        +listCourses() List
        +activateCourse(int)
        +deactivateCourse(int)
    }
    class EnrollmentService {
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
    class AppConstants
    class MenuOptions
    class EntityNotFoundException
    class InvalidInputException
    class ConsoleMenu {
        +start()
    }
    class Main {
        +main(args)$
    }

    Person <|-- Student
    Person <|-- Trainer
    Enrollment --> EnrollmentStatus
    Enrollment ..> Student : refers to by studentId
    Enrollment ..> Course : refers to by courseId

    StudentRepository o-- Student
    CourseRepository o-- Course
    EnrollmentRepository o-- Enrollment

    StudentService --> StudentRepository : uses
    CourseService --> CourseRepository : uses
    EnrollmentService --> EnrollmentRepository : uses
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

    ConsoleMenu --> StudentService
    ConsoleMenu --> CourseService
    ConsoleMenu --> EnrollmentService
    ConsoleMenu ..> MenuOptions
    ConsoleMenu ..> AppConstants
    Main --> ConsoleMenu
```

How to read it: `Student` and `Trainer` **inherit** from `Person`. Each repository **owns** an `ArrayList` of its
entity. Each service **uses** its repository for storage, and `EnrollmentService` also uses the other two
services to check that a student and a course exist before it creates an `Enrollment`. `ConsoleMenu` only
talks to the services, and `Main` only starts `ConsoleMenu`.

## Documentation

- [`docs/Setup_Instructions.md`](docs/Setup_Instructions.md) – JDK setup and Hello World
- [`docs/JVM_Basics.md`](docs/JVM_Basics.md) – JDK vs JRE vs JVM, bytecode, "write once, run anywhere"
- [`docs/Design_Notes.md`](docs/Design_Notes.md) – why `ArrayList`, where `static` and inheritance are used

## Possible future improvements

Save data to a file or database (only the repository classes would need to change), add a `Trainer`
management menu, and replace the `ArrayList` searches with a `HashMap` keyed by ID once collections are
covered in more depth.
