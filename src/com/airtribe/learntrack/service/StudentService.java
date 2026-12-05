package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * All business logic for students. Data lives in an in-memory ArrayList.
 */
public class StudentService {

    private final ArrayList<Student> students = new ArrayList<>();

    /** Add a student with an email address. */
    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        String validFirstName = InputValidator.requireNonBlank(firstName, "First name");
        String validLastName = InputValidator.requireNonBlank(lastName, "Last name");
        String validBatch = InputValidator.requireNonBlank(batch, "Batch");
        String validEmail = InputValidator.validateOptionalEmail(email);

        // Validate first, generate the ID last, so a failed add never wastes an ID.
        Student student = new Student(IdGenerator.getNextStudentId(),
                validFirstName, validLastName, validEmail, validBatch);
        students.add(student);
        return student;
    }

    /** Overloaded: add a student without an email address. */
    public Student addStudent(String firstName, String lastName, String batch)
            throws InvalidInputException {
        return addStudent(firstName, lastName, "", batch);
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student", id);
    }

    /** Case-insensitive search on name or email. */
    public List<Student> searchStudents(String keyword) {
        List<Student> matches = new ArrayList<>();
        if (InputValidator.isBlank(keyword)) {
            return matches;
        }
        String needle = keyword.trim().toLowerCase();
        for (Student student : students) {
            boolean nameMatches = student.getFullName().toLowerCase().contains(needle);
            boolean emailMatches = student.getEmail() != null
                    && student.getEmail().toLowerCase().contains(needle);
            if (nameMatches || emailMatches) {
                matches.add(student);
            }
        }
        return matches;
    }

    /** All students. Returns a copy so callers cannot change our internal list. */
    public List<Student> listStudents() {
        return new ArrayList<>(students);
    }

    /** Overloaded: optionally keep only the active students. */
    public List<Student> listStudents(boolean activeOnly) {
        if (!activeOnly) {
            return listStudents();
        }
        List<Student> activeStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.isActive()) {
                activeStudents.add(student);
            }
        }
        return activeStudents;
    }

    /** Blank arguments mean "keep the current value". */
    public Student updateStudent(int id, String firstName, String lastName, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);

        // Check the email before changing anything, so a bad email cannot leave a half-updated student.
        String newEmail = InputValidator.isBlank(email)
                ? student.getEmail()
                : InputValidator.validateOptionalEmail(email);

        if (!InputValidator.isBlank(firstName)) {
            student.setFirstName(firstName.trim());
        }
        if (!InputValidator.isBlank(lastName)) {
            student.setLastName(lastName.trim());
        }
        if (!InputValidator.isBlank(batch)) {
            student.setBatch(batch.trim());
        }
        student.setEmail(newEmail);
        return student;
    }

    /** Soft delete: the student stays in the list but is marked inactive. */
    public void deactivateStudent(int id) throws EntityNotFoundException {
        findStudentById(id).setActive(false);
    }

    public void activateStudent(int id) throws EntityNotFoundException {
        findStudentById(id).setActive(true);
    }

    /** Hard delete: removes the student from the list completely. */
    public void removeStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        students.remove(student);
    }

    public int getStudentCount() {
        return students.size();
    }
}
