package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;
import java.util.List;

/**
 * In-memory storage for students. This is the only class that touches the
 * ArrayList; it stores and finds, while the business rules live in the service.
 */
public class StudentRepository {

    private final ArrayList<Student> students = new ArrayList<>();

    public void save(Student student) {
        students.add(student);
    }

    /** Returns the student with this ID, or null if there is none. */
    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    /** Returns a copy, so callers cannot change the stored list by accident. */
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public boolean delete(Student student) {
        return students.remove(student);
    }

    public int count() {
        return students.size();
    }
}
