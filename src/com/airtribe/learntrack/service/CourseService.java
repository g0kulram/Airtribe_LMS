package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.List;

public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String name, int durationWeeks) {
        InputValidator.validateString(name, "Course Name");
        InputValidator.validatePositiveNumber(durationWeeks, "Duration");

        String courseId = IdGenerator.generateCourseId();
        Course course = new Course(courseId, name, durationWeeks);
        courseRepository.save(course);
        return course;
    }

    public Course getCourseById(String id) throws EntityNotFoundException {
        Course course = courseRepository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course record with ID '" + id + "' could not be found.");
        }
        return course;
    }

    public List<Course> listAllCourses() {
        return courseRepository.findAll();
    }

    public void removeCourse(String id) throws EntityNotFoundException {
        boolean removed = courseRepository.deleteById(id);
        if (!removed) {
            throw new EntityNotFoundException("Cannot delete. Course record with ID '" + id + "' could not be found.");
        }
    }
}