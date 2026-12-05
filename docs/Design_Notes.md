# Design Notes

## Why `ArrayList` instead of an array?

A plain array has a **fixed size** chosen when it is created. LearnTrack does not know in advance how many
students, courses or enrollments an admin will add, so a fixed array would either waste space or run out of room
and force me to write code that creates a bigger array and copies everything across.

An `ArrayList` solves this: it **grows automatically** when `add()` is called, and it has ready-made methods
(`add`, `remove`, `size`, `isEmpty`, `contains`) so the service code stays short and readable. It is also
easy to loop over with a for-each loop. The trade-off is that it only stores objects (not primitives like
`int`) and it adds a tiny bit of overhead, which does not matter for an app this size.

Each service (`StudentService`, `CourseService`, `EnrollmentService`) owns one private `ArrayList`. The `list...`
methods return a **copy** of the list so other classes cannot change the service's data behind its back.

## Where I used `static` members and why

- **`IdGenerator`** has `private static int studentIdCounter`, `courseIdCounter` and `enrollmentIdCounter`,
  plus static methods `getNextStudentId()`, `getNextCourseId()` and `getNextEnrollmentId()`.
  An ID counter belongs to the *whole program*, not to one student, so it must be `static` (one copy shared
  by everyone). Static methods mean I can call `IdGenerator.getNextStudentId()` without creating an object.
  Its constructor is `private` because there is nothing to instantiate.
- **`InputValidator`** is a utility class: all methods are `static` because they do not need any object
  state; they just take input and return a result or throw.
- **`Main`** has `static` fields for the `Scanner` and the three services, because `main` is `static` and there
  is only ever one of each in the running application. The helper methods (`readLine`, `readInt`, ...) are
  static for the same reason.

Everything else (entities, services) is normal instance state, so each object keeps its own data.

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

- **Separation of concerns:** `entity` classes only hold data, `service` classes hold the rules (validation,
  duplicate checks, soft delete), and `ui.Main` only prints menus, reads input and calls services.
- **Encapsulation:** all entity fields are `private` with public getters and setters.
- **Constructor overloading:** `Student` can be created with or without an email. The services overload too:
  `addStudent(first, last, batch)` vs `addStudent(first, last, email, batch)`, `addCourse(...)` with or without
  a description, and `listStudents()` vs `listStudents(boolean activeOnly)`.
- **Soft delete:** students are *deactivated* (`active = false`) rather than removed, so their enrollment history
  is kept. `removeStudent` exists in the service for completeness but is not exposed in the menu.
- **Custom exceptions:** `EntityNotFoundException` (unknown ID) and `InvalidInputException` (rule broken).
  Services throw them; `Main` catches them and prints a friendly message so the program never crashes.
  Number parsing is wrapped in `try`/`catch` inside `InputValidator.parseInt`.
- **Enrollment stores IDs, not objects:** `Enrollment` holds `studentId` and `courseId`, and
  `EnrollmentService` asks `StudentService` / `CourseService` to look them up. This keeps entities simple
  and avoids two copies of the same student drifting out of sync.
- **Enum for status:** `EnrollmentStatus` (`ACTIVE`, `COMPLETED`, `CANCELLED`) means a typo like `"ACTVE"` is
  impossible.
- **Clean code:** methods are short and single-purpose, and names say what they do
  (`findStudentById`, `markCompleted`, `hasActiveEnrollment`).
