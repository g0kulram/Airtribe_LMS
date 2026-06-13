package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;
import java.util.List;

public class CourseRepository {
    private final List<Course> courses = new ArrayList<>();

    public void save(Course course) {
        courses.add(course);
    }

    public Course findById(String id) {
        for (Course course : courses) {
            if (course.getCourseId().equalsIgnoreCase(id)) {
                return course;
            }
        }
        return null;
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public boolean deleteById(String id) {
        Course course = findById(id);
        if (course != null) {
            courses.remove(course);
            return true;
        }
        return false;
    }
}