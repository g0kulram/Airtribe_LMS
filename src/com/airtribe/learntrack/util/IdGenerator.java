package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentCounter = 1000;
    private static int courseCounter = 5000;
    private static int enrollmentCounter = 8000;

    private IdGenerator() {}

    public static synchronized String generateStudentId() {
        studentCounter++;
        return "STU" + studentCounter;
    }

    public static synchronized String generateCourseId() {
        courseCounter++;
        return "CRS" + courseCounter;
    }

    public static synchronized String generateEnrollmentId() {
        enrollmentCounter++;
        return "ENR" + enrollmentCounter;
    }
}