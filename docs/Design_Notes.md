# Design Notes

## Layers at a glance

```
Main  ->  ui.ConsoleMenu  ->  service.*  ->  repository.*  ->  ArrayList<entity>
```

- **entity** – plain data classes (`Person`, `Student`, `Trainer`, `Course`, `Enrollment`).
- **repository** – stores and finds entities in memory. Only these classes touch the `ArrayList`s.
- **service** – the rules: validation, duplicate checks, soft delete, enrollment checks.
- **ui** – `ConsoleMenu` prints menus, reads input and calls services. `Main` just starts it.

Each layer only talks to the one below it, so a change stays in one place. For example, saving data to a file
later would only change the repository classes.

## Why `ArrayList` instead of an array?

A plain array has a **fixed size** chosen when it is created. LearnTrack does not know in advance how many
students, courses or enrollments an admin will add, so a fixed array would either waste space or run out of room
and force me to write code that creates a bigger array and copies everything across.

An `ArrayList` solves this: it **grows automatically** when `add()` is called, and it has ready-made methods
(`add`, `remove`, `size`, `isEmpty`, `contains`) so the code stays short and readable. It is also easy to loop
over with a for-each loop. The trade-off is that it only stores objects (not primitives like `int`) and it adds
a tiny bit of overhead, which does not matter for an app this size.

Each repository (`StudentRepository`, `CourseRepository`, `EnrollmentRepository`) owns one private `ArrayList`.
Its `findAll()` method returns a **copy** of the list so other classes cannot change the stored data behind its
back.

## Where I used `static` members and why

- **`IdGenerator`** has `private static int studentIdCounter`, `courseIdCounter` and `enrollmentIdCounter`,
  plus static methods `getNextStudentId()`, `getNextCourseId()` and `getNextEnrollmentId()`.
  An ID counter belongs to the *whole program*, not to one student, so it must be `static` (one copy shared
  by everyone). Static methods mean I can call `IdGenerator.getNextStudentId()` without creating an object.
  Its constructor is `private` because there is nothing to instantiate.
- **`InputValidator`** is a utility class: all methods are `static` because they do not need any object
  state; they just take input and return a result or throw.
- **`AppConstants` and `MenuOptions`** hold `public static final` constants. They are shared by the whole
  program, so there is one copy, and `MenuOptions.STUDENT_ADD` reads better than a bare `1`.
- **`Main.main`** is `static` because Java must be able to start the program before any object exists.
  After that, everything else (`ConsoleMenu`, services, repositories) is normal instance code.

Entities, repositories and services use instance state, so each object keeps its own data.

## Where I used inheritance and what I gained

- `Person` is the base class and holds the fields every person has: `id`, `firstName`, `lastName`, `email`.
  `Student extends Person` and `Trainer extends Person`.
- Constructors call `super(...)` to pass the shared fields up to `Person`, so the code for storing them is
  written only once.
- `Person.getDisplayName()` returns the full name. `Student` and `Trainer` **override** it to add their own
  details (batch for a student, expertise for a trainer).
- **Polymorphism:** menu option 4 builds a `List<Person>` containing a `Trainer` and all the students and calls
  `getDisplayName()` on each one. The same method call gives a different result depending on the real object
  type, and the loop does not need `if`/`instanceof` checks.

What I gained: no duplicated name/email fields and getters, and a single place to change if every person later
needs a new field (for example a phone number).

## Other design decisions

- **Separation of concerns:** entities hold data, repositories store it, services hold the rules, and the UI
  only talks to the user.
- **Encapsulation:** all entity fields are `private` with public getters and setters.
- **Constructor and method overloading:** `Student` can be created with or without an email. The services
  overload too: `addStudent(first, last, batch)` vs `addStudent(first, last, email, batch)`, `addCourse(...)`
  with or without a description, and `listStudents()` vs `listStudents(boolean activeOnly)`.
- **Soft delete:** students are *deactivated* (`active = false`) rather than removed, so their enrollment history
  is kept. `removeStudent` exists in the service for completeness but is not exposed in the menu.
- **Custom exceptions:** `EntityNotFoundException` (unknown ID) and `InvalidInputException` (rule broken).
  Services throw them; `ConsoleMenu` catches them and prints a friendly message so the program never crashes.
  Number parsing is wrapped in `try`/`catch` inside `InputValidator.parseInt`.
- **Repositories return `null` when nothing is found,** and the service turns that into an
  `EntityNotFoundException`. That keeps the repository simple and puts the error handling in one place.
- **Enrollment stores IDs, not objects:** `Enrollment` holds `studentId` and `courseId`, and
  `EnrollmentService` asks `StudentService` / `CourseService` to look them up. This keeps entities simple
  and avoids two copies of the same student drifting out of sync.
- **Enum for status:** `EnrollmentStatus` (`ACTIVE`, `COMPLETED`, `CANCELLED`) lives in the `enums` package, so a
  typo like `"ACTVE"` is impossible.
- **Clean code:** methods are short and single-purpose, and names say what they do
  (`findStudentById`, `markCompleted`, `hasActiveEnrollment`).
