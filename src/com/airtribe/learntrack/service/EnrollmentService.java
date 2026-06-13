package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentRepository studentRepository,
                             CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Enrollment enrollStudent(String studentId, String courseId) throws EntityNotFoundException {
        Student student = studentRepository.findById(studentId);
        if (student == null) {
            throw new EntityNotFoundException("Enrollment failed. Student with ID '" + studentId + "' does not exist.");
        }

        Course course = courseRepository.findById(courseId);
        if (course == null) {
            throw new EntityNotFoundException("Enrollment failed. Course with ID '" + courseId + "' does not exist.");
        }

        List<Enrollment> existingEnrollments = enrollmentRepository.findByStudentId(studentId);
        for (Enrollment activeCheck : existingEnrollments) {
            if (activeCheck.getCourse().getCourseId().equalsIgnoreCase(courseId) &&
                    activeCheck.getStatus() == EnrollmentStatus.ENROLLED) {
                throw new InvalidInputException("Student is already actively enrolled within this course module.");
            }
        }

        String enrollmentId = IdGenerator.generateEnrollmentId();
        Enrollment enrollment = new Enrollment(enrollmentId, student, course);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    public void updateStatus(String enrollmentId, EnrollmentStatus newStatus) throws EntityNotFoundException {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment reference ID '" + enrollmentId + "' was not found.");
        }
        enrollment.setStatus(newStatus);
    }

    public List<Enrollment> listAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public List<Enrollment> getEnrollmentsByStudent(String studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }
}