package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;

import java.util.ArrayList;
import java.util.List;

/**
 * In-memory storage for courses.
 */
public class CourseRepository {

    private final ArrayList<Course> courses = new ArrayList<>();

    public void save(Course course) {
        courses.add(course);
    }

    /** Returns the course with this ID, or null if there is none. */
    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public int count() {
        return courses.size();
    }
}
