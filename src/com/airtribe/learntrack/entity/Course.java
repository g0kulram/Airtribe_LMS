package com.airtribe.learntrack.entity;

public class Course {
    private String courseId;
    private String courseName;
    private int durationWeeks;

    public Course() {
    }

    public Course(String courseId, String courseName, int durationWeeks) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.durationWeeks = durationWeeks;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getDurationWeeks() {
        return durationWeeks;
    }

    public void setDurationWeeks(int durationWeeks) {
        this.durationWeeks = durationWeeks;
    }

    @Override
    public String toString() {
        return "Course [ID: " + courseId + ", Name: " + courseName + ", Duration: " + durationWeeks + " weeks]";
    }
}