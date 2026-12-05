package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

/**
 * Business logic for courses. Storage is delegated to the CourseRepository.
 */
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public Course addCourse(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {
        String validName = InputValidator.requireNonBlank(courseName, "Course name");
        int validDuration = InputValidator.requirePositive(durationInWeeks, "Duration in weeks");
        String validDescription = InputValidator.isBlank(description) ? "" : description.trim();

        Course course = new Course(IdGenerator.getNextCourseId(), validName, validDescription, validDuration);
        repository.save(course);
        return course;
    }

    /** Overloaded: add a course without a description. */
    public Course addCourse(String courseName, int durationInWeeks) throws InvalidInputException {
        return addCourse(courseName, "", durationInWeeks);
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        Course course = repository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course", id);
        }
        return course;
    }

    public List<Course> listCourses() {
        return repository.findAll();
    }

    public void activateCourse(int id) throws EntityNotFoundException {
        findCourseById(id).setActive(true);
    }

    public void deactivateCourse(int id) throws EntityNotFoundException {
        findCourseById(id).setActive(false);
    }

    public int getCourseCount() {
        return repository.count();
    }
}
