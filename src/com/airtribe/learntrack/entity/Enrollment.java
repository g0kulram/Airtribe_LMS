package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.enums.EnrollmentStatus;

public class Enrollment {
    private String enrollmentId;
    private Student student;
    private Course course;
    private EnrollmentStatus status;

    public Enrollment() {
    }

    public Enrollment(String enrollmentId, Student student, Course course) {
        this.enrollmentId = enrollmentId;
        this.student = student;
        this.course = course;
        this.status = EnrollmentStatus.ENROLLED;
    }

    public String getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(String enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Enrollment [Enrollment ID: " + enrollmentId +
                ", Student ID: " + student.getId() +
                ", Student Name: " + student.getName() +
                ", Course: " + course.getCourseName() +
                ", Status: " + status + "]";
    }
}