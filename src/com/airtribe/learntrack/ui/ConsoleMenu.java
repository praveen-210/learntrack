package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Trainer;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * The menu-driven console UI. It only shows menus, reads input and calls the
 * services; every rule lives in the service classes.
 */
public class ConsoleMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;

    /** Builds the layers bottom-up: repositories, then services that use them. */
    public ConsoleMenu() {
        StudentRepository studentRepository = new StudentRepository();
        CourseRepository courseRepository = new CourseRepository();
        EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

        this.studentService = new StudentService(studentRepository);
        this.courseService = new CourseService(courseRepository);
        this.enrollmentService =
                new EnrollmentService(enrollmentRepository, studentService, courseService);
    }

    public void start() {
        System.out.println(AppConstants.BANNER_LINE);
        System.out.println("   " + AppConstants.APP_TITLE);
        System.out.println(AppConstants.BANNER_LINE);

        boolean running = true;
        while (running) {
            printMainMenu();
            switch (readMenuChoice()) {
                case MenuOptions.MAIN_STUDENTS:
                    runStudentMenu();
                    break;
                case MenuOptions.MAIN_COURSES:
                    runCourseMenu();
                    break;
                case MenuOptions.MAIN_ENROLLMENTS:
                    runEnrollmentMenu();
                    break;
                case MenuOptions.MAIN_POLYMORPHISM_DEMO:
                    showPolymorphismDemo();
                    break;
                case MenuOptions.EXIT_OR_BACK:
                    running = false;
                    break;
                default:
                    System.out.println(AppConstants.ERROR_PREFIX + AppConstants.MSG_INVALID_OPTION);
            }
        }
        System.out.println(AppConstants.MSG_GOODBYE);
    }

    // ------------------------------------------------------------------
    // Menus
    // ------------------------------------------------------------------

    private void printMainMenu() {
        System.out.println();
        System.out.println("--- MAIN MENU ---");
        System.out.println("1. Student management");
        System.out.println("2. Course management");
        System.out.println("3. Enrollment management");
        System.out.println("4. Polymorphism demo (people directory)");
        System.out.println("0. Exit");
    }

    private void runStudentMenu() {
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
                case MenuOptions.STUDENT_ADD:
                    addStudent();
                    break;
                case MenuOptions.STUDENT_VIEW_ALL:
                    viewAllStudents();
                    break;
                case MenuOptions.STUDENT_SEARCH_BY_ID:
                    searchStudentById();
                    break;
                case MenuOptions.STUDENT_SEARCH_BY_KEYWORD:
                    searchStudentsByKeyword();
                    break;
                case MenuOptions.STUDENT_UPDATE:
                    updateStudent();
                    break;
                case MenuOptions.STUDENT_DEACTIVATE:
                    deactivateStudent();
                    break;
                case MenuOptions.EXIT_OR_BACK:
                    back = true;
                    break;
                default:
                    System.out.println(AppConstants.ERROR_PREFIX + AppConstants.MSG_INVALID_OPTION);
            }
        }
    }

    private void runCourseMenu() {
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
                case MenuOptions.COURSE_ADD:
                    addCourse();
                    break;
                case MenuOptions.COURSE_VIEW_ALL:
                    viewAllCourses();
                    break;
                case MenuOptions.COURSE_ACTIVATE:
                    setCourseActive(true);
                    break;
                case MenuOptions.COURSE_DEACTIVATE:
                    setCourseActive(false);
                    break;
                case MenuOptions.EXIT_OR_BACK:
                    back = true;
                    break;
                default:
                    System.out.println(AppConstants.ERROR_PREFIX + AppConstants.MSG_INVALID_OPTION);
            }
        }
    }

    private void runEnrollmentMenu() {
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
                case MenuOptions.ENROLLMENT_ENROLL:
                    enrollStudent();
                    break;
                case MenuOptions.ENROLLMENT_VIEW_FOR_STUDENT:
                    viewEnrollmentsForStudent();
                    break;
                case MenuOptions.ENROLLMENT_VIEW_ALL:
                    viewAllEnrollments();
                    break;
                case MenuOptions.ENROLLMENT_COMPLETE:
                    completeEnrollment();
                    break;
                case MenuOptions.ENROLLMENT_CANCEL:
                    cancelEnrollment();
                    break;
                case MenuOptions.EXIT_OR_BACK:
                    back = true;
                    break;
                default:
                    System.out.println(AppConstants.ERROR_PREFIX + AppConstants.MSG_INVALID_OPTION);
            }
        }
    }

    // ------------------------------------------------------------------
    // Student actions
    // ------------------------------------------------------------------

    private void addStudent() {
        try {
            String firstName = readLine("First name: ");
            String lastName = readLine("Last name: ");
            String email = readLine("Email (press Enter to skip): ");
            String batch = readLine("Batch (e.g. 2026-A): ");

            Student student;
            if (email.isEmpty()) {
                student = studentService.addStudent(firstName, lastName, batch);
            } else {
                student = studentService.addStudent(firstName, lastName, email, batch);
            }
            System.out.println("  Student added: " + student);
        } catch (InvalidInputException e) {
            showError(e);
        }
    }

    private void viewAllStudents() {
        List<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("  No students yet. Add one from the student menu.");
            return;
        }
        for (Student student : students) {
            System.out.println("  " + student);
        }
    }

    private void searchStudentById() {
        int id = readInt("Student ID: ");
        try {
            System.out.println("  " + studentService.findStudentById(id));
        } catch (EntityNotFoundException e) {
            showError(e);
        }
    }

    private void searchStudentsByKeyword() {
        String keyword = readLine("Name or email contains: ");
        List<Student> matches = studentService.searchStudents(keyword);
        if (matches.isEmpty()) {
            System.out.println("  No students matched '" + keyword + "'.");
            return;
        }
        for (Student student : matches) {
            System.out.println("  " + student);
        }
    }

    private void updateStudent() {
        int id = readInt("Student ID to update: ");
        try {
            System.out.println("  Current: " + studentService.findStudentById(id));
            System.out.println("  (press Enter to keep the current value)");
            String firstName = readLine("New first name: ");
            String lastName = readLine("New last name: ");
            String email = readLine("New email: ");
            String batch = readLine("New batch: ");

            Student updated = studentService.updateStudent(id, firstName, lastName, email, batch);
            System.out.println("  Updated: " + updated);
        } catch (EntityNotFoundException | InvalidInputException e) {
            showError(e);
        }
    }

    private void deactivateStudent() {
        int id = readInt("Student ID to deactivate: ");
        try {
            studentService.deactivateStudent(id);
            System.out.println("  Student " + id + " is now " + AppConstants.STATUS_INACTIVE + ".");
        } catch (EntityNotFoundException e) {
            showError(e);
        }
    }

    // ------------------------------------------------------------------
    // Course actions
    // ------------------------------------------------------------------

    private void addCourse() {
        try {
            String name = readLine("Course name: ");
            String description = readLine("Description (press Enter to skip): ");
            int weeks = readInt("Duration in weeks: ");

            Course course;
            if (description.isEmpty()) {
                course = courseService.addCourse(name, weeks);
            } else {
                course = courseService.addCourse(name, description, weeks);
            }
            System.out.println("  Course added: " + course);
        } catch (InvalidInputException e) {
            showError(e);
        }
    }

    private void viewAllCourses() {
        List<Course> courses = courseService.listCourses();
        if (courses.isEmpty()) {
            System.out.println("  No courses yet. Add one from the course menu.");
            return;
        }
        for (Course course : courses) {
            System.out.println("  " + course);
        }
    }

    private void setCourseActive(boolean active) {
        int id = readInt("Course ID: ");
        try {
            if (active) {
                courseService.activateCourse(id);
            } else {
                courseService.deactivateCourse(id);
            }
            String status = active ? AppConstants.STATUS_ACTIVE : AppConstants.STATUS_INACTIVE;
            System.out.println("  Course " + id + " is now " + status + ".");
        } catch (EntityNotFoundException e) {
            showError(e);
        }
    }

    // ------------------------------------------------------------------
    // Enrollment actions
    // ------------------------------------------------------------------

    private void enrollStudent() {
        int studentId = readInt("Student ID: ");
        int courseId = readInt("Course ID: ");
        try {
            Enrollment enrollment = enrollmentService.enroll(studentId, courseId);
            System.out.println("  Enrolled: " + describeEnrollment(enrollment));
        } catch (EntityNotFoundException | InvalidInputException e) {
            showError(e);
        }
    }

    private void viewEnrollmentsForStudent() {
        int studentId = readInt("Student ID: ");
        try {
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsForStudent(studentId);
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

    private void viewAllEnrollments() {
        List<Enrollment> enrollments = enrollmentService.listEnrollments();
        if (enrollments.isEmpty()) {
            System.out.println("  No enrollments yet.");
            return;
        }
        for (Enrollment enrollment : enrollments) {
            System.out.println("  " + describeEnrollment(enrollment));
        }
    }

    private void completeEnrollment() {
        int id = readInt("Enrollment ID: ");
        try {
            enrollmentService.markCompleted(id);
            System.out.println("  Enrollment " + id + " marked COMPLETED.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            showError(e);
        }
    }

    private void cancelEnrollment() {
        int id = readInt("Enrollment ID: ");
        try {
            enrollmentService.markCancelled(id);
            System.out.println("  Enrollment " + id + " marked CANCELLED.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            showError(e);
        }
    }

    private String describeEnrollment(Enrollment enrollment) {
        return enrollment + " (" + courseNameFor(enrollment.getCourseId()) + ")";
    }

    private String courseNameFor(int courseId) {
        try {
            return courseService.findCourseById(courseId).getCourseName();
        } catch (EntityNotFoundException e) {
            return "unknown course";
        }
    }

    // ------------------------------------------------------------------
    // Polymorphism demo
    // ------------------------------------------------------------------

    /** One list of Person, many kinds of person: each prints itself differently. */
    private void showPolymorphismDemo() {
        List<Person> people = new ArrayList<>();
        people.add(new Trainer(1, "Anita", "Rao", "anita.rao@learntrack.com", "Core Java"));
        people.addAll(studentService.listStudents());

        System.out.println("  Same call, getDisplayName(), different behaviour:");
        for (Person person : people) {
            System.out.println("  - " + person.getDisplayName());
        }
    }

    // ------------------------------------------------------------------
    // Input helpers
    // ------------------------------------------------------------------

    private String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("Input closed. Exiting LearnTrack.");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    /** Reads a menu choice; returns INVALID_OPTION if the text is not a number. */
    private int readMenuChoice() {
        String text = readLine("Choose an option: ");
        try {
            return InputValidator.parseInt(text, "Menu option");
        } catch (InvalidInputException e) {
            showError(e);
            return MenuOptions.INVALID_OPTION;
        }
    }

    /** Keeps asking until the user types a whole number. */
    private int readInt(String prompt) {
        while (true) {
            String text = readLine(prompt);
            try {
                return InputValidator.parseInt(text, "Value");
            } catch (InvalidInputException e) {
                showError(e);
            }
        }
    }

    private void showError(Exception e) {
        System.out.println(AppConstants.ERROR_PREFIX + e.getMessage());
    }
}
