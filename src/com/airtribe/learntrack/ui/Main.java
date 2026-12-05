package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Trainer;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Console UI. Main only shows menus, reads input and calls the services;
 * every rule lives in the service classes.
 */
public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final StudentService STUDENT_SERVICE = new StudentService();
    private static final CourseService COURSE_SERVICE = new CourseService();
    private static final EnrollmentService ENROLLMENT_SERVICE =
            new EnrollmentService(STUDENT_SERVICE, COURSE_SERVICE);

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("   LearnTrack - Student & Course Manager");
        System.out.println("=====================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readMenuChoice();
            switch (choice) {
                case 1:
                    runStudentMenu();
                    break;
                case 2:
                    runCourseMenu();
                    break;
                case 3:
                    runEnrollmentMenu();
                    break;
                case 4:
                    showPolymorphismDemo();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("  ! Invalid option. Please choose a number from the menu.");
            }
        }
        System.out.println("Thanks for using LearnTrack. Goodbye!");
    }

    // ------------------------------------------------------------------
    // Menus
    // ------------------------------------------------------------------

    private static void printMainMenu() {
        System.out.println();
        System.out.println("--- MAIN MENU ---");
        System.out.println("1. Student management");
        System.out.println("2. Course management");
        System.out.println("3. Enrollment management");
        System.out.println("4. Polymorphism demo (people directory)");
        System.out.println("0. Exit");
    }

    private static void runStudentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- STUDENT MENU ---");
            System.out.println("1. Add new student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Search students by name or email");
            System.out.println("5. Update student");
            System.out.println("6. Deactivate student");
            System.out.println("0. Back");
            switch (readMenuChoice()) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudentById();
                    break;
                case 4:
                    searchStudentsByKeyword();
                    break;
                case 5:
                    updateStudent();
                    break;
                case 6:
                    deactivateStudent();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("  ! Invalid option. Please choose a number from the menu.");
            }
        }
    }

    private static void runCourseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- COURSE MENU ---");
            System.out.println("1. Add new course");
            System.out.println("2. View all courses");
            System.out.println("3. Activate course");
            System.out.println("4. Deactivate course");
            System.out.println("0. Back");
            switch (readMenuChoice()) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewAllCourses();
                    break;
                case 3:
                    setCourseActive(true);
                    break;
                case 4:
                    setCourseActive(false);
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("  ! Invalid option. Please choose a number from the menu.");
            }
        }
    }

    private static void runEnrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- ENROLLMENT MENU ---");
            System.out.println("1. Enroll a student in a course");
            System.out.println("2. View enrollments for a student");
            System.out.println("3. View all enrollments");
            System.out.println("4. Mark enrollment as completed");
            System.out.println("5. Mark enrollment as cancelled");
            System.out.println("0. Back");
            switch (readMenuChoice()) {
                case 1:
                    enrollStudent();
                    break;
                case 2:
                    viewEnrollmentsForStudent();
                    break;
                case 3:
                    viewAllEnrollments();
                    break;
                case 4:
                    completeEnrollment();
                    break;
                case 5:
                    cancelEnrollment();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("  ! Invalid option. Please choose a number from the menu.");
            }
        }
    }

    // ------------------------------------------------------------------
    // Student actions
    // ------------------------------------------------------------------

    private static void addStudent() {
        try {
            String firstName = readLine("First name: ");
            String lastName = readLine("Last name: ");
            String email = readLine("Email (press Enter to skip): ");
            String batch = readLine("Batch (e.g. 2026-A): ");

            Student student;
            if (email.isEmpty()) {
                student = STUDENT_SERVICE.addStudent(firstName, lastName, batch);
            } else {
                student = STUDENT_SERVICE.addStudent(firstName, lastName, email, batch);
            }
            System.out.println("  Student added: " + student);
        } catch (InvalidInputException e) {
            showError(e);
        }
    }

    private static void viewAllStudents() {
        List<Student> students = STUDENT_SERVICE.listStudents();
        if (students.isEmpty()) {
            System.out.println("  No students yet. Add one from the student menu.");
            return;
        }
        for (Student student : students) {
            System.out.println("  " + student);
        }
    }

    private static void searchStudentById() {
        int id = readInt("Student ID: ");
        try {
            System.out.println("  " + STUDENT_SERVICE.findStudentById(id));
        } catch (EntityNotFoundException e) {
            showError(e);
        }
    }

    private static void searchStudentsByKeyword() {
        String keyword = readLine("Name or email contains: ");
        List<Student> matches = STUDENT_SERVICE.searchStudents(keyword);
        if (matches.isEmpty()) {
            System.out.println("  No students matched '" + keyword + "'.");
            return;
        }
        for (Student student : matches) {
            System.out.println("  " + student);
        }
    }

    private static void updateStudent() {
        int id = readInt("Student ID to update: ");
        try {
            System.out.println("  Current: " + STUDENT_SERVICE.findStudentById(id));
            System.out.println("  (press Enter to keep the current value)");
            String firstName = readLine("New first name: ");
            String lastName = readLine("New last name: ");
            String email = readLine("New email: ");
            String batch = readLine("New batch: ");

            Student updated = STUDENT_SERVICE.updateStudent(id, firstName, lastName, email, batch);
            System.out.println("  Updated: " + updated);
        } catch (EntityNotFoundException | InvalidInputException e) {
            showError(e);
        }
    }

    private static void deactivateStudent() {
        int id = readInt("Student ID to deactivate: ");
        try {
            STUDENT_SERVICE.deactivateStudent(id);
            System.out.println("  Student " + id + " is now INACTIVE.");
        } catch (EntityNotFoundException e) {
            showError(e);
        }
    }

    // ------------------------------------------------------------------
    // Course actions
    // ------------------------------------------------------------------

    private static void addCourse() {
        try {
            String name = readLine("Course name: ");
            String description = readLine("Description (press Enter to skip): ");
            int weeks = readInt("Duration in weeks: ");

            Course course;
            if (description.isEmpty()) {
                course = COURSE_SERVICE.addCourse(name, weeks);
            } else {
                course = COURSE_SERVICE.addCourse(name, description, weeks);
            }
            System.out.println("  Course added: " + course);
        } catch (InvalidInputException e) {
            showError(e);
        }
    }

    private static void viewAllCourses() {
        List<Course> courses = COURSE_SERVICE.listCourses();
        if (courses.isEmpty()) {
            System.out.println("  No courses yet. Add one from the course menu.");
            return;
        }
        for (Course course : courses) {
            System.out.println("  " + course);
        }
    }

    private static void setCourseActive(boolean active) {
        int id = readInt("Course ID: ");
        try {
            if (active) {
                COURSE_SERVICE.activateCourse(id);
            } else {
                COURSE_SERVICE.deactivateCourse(id);
            }
            System.out.println("  Course " + id + " is now " + (active ? "ACTIVE." : "INACTIVE."));
        } catch (EntityNotFoundException e) {
            showError(e);
        }
    }

    // ------------------------------------------------------------------
    // Enrollment actions
    // ------------------------------------------------------------------

    private static void enrollStudent() {
        int studentId = readInt("Student ID: ");
        int courseId = readInt("Course ID: ");
        try {
            Enrollment enrollment = ENROLLMENT_SERVICE.enroll(studentId, courseId);
            System.out.println("  Enrolled: " + describeEnrollment(enrollment));
        } catch (EntityNotFoundException | InvalidInputException e) {
            showError(e);
        }
    }

    private static void viewEnrollmentsForStudent() {
        int studentId = readInt("Student ID: ");
        try {
            List<Enrollment> enrollments = ENROLLMENT_SERVICE.getEnrollmentsForStudent(studentId);
            if (enrollments.isEmpty()) {
                System.out.println("  Student " + studentId + " has no enrollments yet.");
                return;
            }
            for (Enrollment enrollment : enrollments) {
                System.out.println("  " + describeEnrollment(enrollment));
            }
        } catch (EntityNotFoundException e) {
            showError(e);
        }
    }

    private static void viewAllEnrollments() {
        List<Enrollment> enrollments = ENROLLMENT_SERVICE.listEnrollments();
        if (enrollments.isEmpty()) {
            System.out.println("  No enrollments yet.");
            return;
        }
        for (Enrollment enrollment : enrollments) {
            System.out.println("  " + describeEnrollment(enrollment));
        }
    }

    private static void completeEnrollment() {
        int id = readInt("Enrollment ID: ");
        try {
            ENROLLMENT_SERVICE.markCompleted(id);
            System.out.println("  Enrollment " + id + " marked COMPLETED.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            showError(e);
        }
    }

    private static void cancelEnrollment() {
        int id = readInt("Enrollment ID: ");
        try {
            ENROLLMENT_SERVICE.markCancelled(id);
            System.out.println("  Enrollment " + id + " marked CANCELLED.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            showError(e);
        }
    }

    private static String describeEnrollment(Enrollment enrollment) {
        return enrollment + " (" + courseNameFor(enrollment.getCourseId()) + ")";
    }

    private static String courseNameFor(int courseId) {
        try {
            return COURSE_SERVICE.findCourseById(courseId).getCourseName();
        } catch (EntityNotFoundException e) {
            return "unknown course";
        }
    }

    // ------------------------------------------------------------------
    // Polymorphism demo
    // ------------------------------------------------------------------

    /** One list of Person, many kinds of person: each prints itself differently. */
    private static void showPolymorphismDemo() {
        List<Person> people = new ArrayList<>();
        people.add(new Trainer(1, "Anita", "Rao", "anita.rao@learntrack.com", "Core Java"));
        people.addAll(STUDENT_SERVICE.listStudents());

        System.out.println("  Same call, getDisplayName(), different behaviour:");
        for (Person person : people) {
            System.out.println("  - " + person.getDisplayName());
        }
    }

    // ------------------------------------------------------------------
    // Input helpers
    // ------------------------------------------------------------------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()) {
            System.out.println();
            System.out.println("Input closed. Exiting LearnTrack.");
            System.exit(0);
        }
        return SCANNER.nextLine().trim();
    }

    /** Reads a menu choice; returns -1 (an invalid option) if the text is not a number. */
    private static int readMenuChoice() {
        String text = readLine("Choose an option: ");
        try {
            return InputValidator.parseInt(text, "Menu option");
        } catch (InvalidInputException e) {
            showError(e);
            return -1;
        }
    }

    /** Keeps asking until the user types a whole number. */
    private static int readInt(String prompt) {
        while (true) {
            String text = readLine(prompt);
            try {
                return InputValidator.parseInt(text, "Value");
            } catch (InvalidInputException e) {
                showError(e);
            }
        }
    }

    private static void showError(Exception e) {
        System.out.println("  ! " + e.getMessage());
    }
}
