package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * All business logic for courses.
 */
public class CourseService {

    private final ArrayList<Course> courses = new ArrayList<>();

    public Course addCourse(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {
        String validName = InputValidator.requireNonBlank(courseName, "Course name");
        int validDuration = InputValidator.requirePositive(durationInWeeks, "Duration in weeks");
        String validDescription = InputValidator.isBlank(description) ? "" : description.trim();

        Course course = new Course(IdGenerator.getNextCourseId(), validName, validDescription, validDuration);
        courses.add(course);
        return course;
    }

    /** Overloaded: add a course without a description. */
    public Course addCourse(String courseName, int durationInWeeks) throws InvalidInputException {
        return addCourse(courseName, "", durationInWeeks);
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course", id);
    }

    public List<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    public void activateCourse(int id) throws EntityNotFoundException {
        findCourseById(id).setActive(true);
    }

    public void deactivateCourse(int id) throws EntityNotFoundException {
        findCourseById(id).setActive(false);
    }

    public int getCourseCount() {
        return courses.size();
    }
}
