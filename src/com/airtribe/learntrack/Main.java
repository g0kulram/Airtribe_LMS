package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner;
    private static StudentService studentService;
    private static CourseService courseService;
    private static EnrollmentService enrollmentService;

    public static void main(String[] args) {
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();
        EnrollmentRepository enrollmentRepo = new EnrollmentRepository();

        studentService = new StudentService(studentRepo);
        courseService = new CourseService(courseRepo);
        enrollmentService = new EnrollmentService(enrollmentRepo, studentRepo, courseRepo);

        scanner = new Scanner(System.in);
        System.out.println("=================================================");
        System.out.println("   Welcome to LearnTrack Management System       ");
        System.out.println("=================================================");

        boolean keepRunning = true;
        while (keepRunning) {
            printMainMenu();
            int choice = readIntegerInput();

            switch (choice) {
                case MenuOptions.MAIN_STUDENT_MGMT:
                    handleStudentMenu();
                    break;
                case MenuOptions.MAIN_COURSE_MGMT:
                    handleCourseMenu();
                    break;
                case MenuOptions.MAIN_ENROLLMENT_MGMT:
                    handleEnrollmentMenu();
                    break;
                case MenuOptions.MAIN_EXIT:
                    keepRunning = false;
                    System.out.println("\nExiting LearnTrack. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid structural option selected. Try again.");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Courses");
        System.out.println("3. Manage Enrollments");
        System.out.println("4. Exit Application");
        System.out.print("Please enter selection criteria: ");
    }

    private static void handleStudentMenu() {
        boolean insideLoop = true;
        while (insideLoop) {
            System.out.println("\n-- Student Management Submenu --");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Registered Students");
            System.out.println("3. Find Student By ID");
            System.out.println("4. Update Student Information");
            System.out.println("5. Remove Student Profile");
            System.out.println("6. Return to Main Menu");
            System.out.print("Choose action: ");

            int action = readIntegerInput();
            try {
                switch (action) {
                    case MenuOptions.SUB_ADD:
                        System.out.print("Enter Student Full Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Student Email Address: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter Major Department: ");
                        String dept = scanner.nextLine();

                        Student added = studentService.addStudent(name, email, dept);
                        System.out.println("Success! Created: " + added);
                        break;

                    case MenuOptions.SUB_VIEW_ALL:
                        List<Student> students = studentService.listAllStudents();
                        if (students.isEmpty()) {
                            System.out.println("No student profiles are registered within this system database.");
                        } else {
                            System.out.println("\n--- Registered Student Accounts ---");
                            for (Student s : students) {
                                System.out.println(s);
                            }
                        }
                        break;

                    case MenuOptions.SUB_FIND:
                        System.out.print("Enter target student lookup ID: ");
                        String searchId = scanner.nextLine();
                        Student match = studentService.getStudentById(searchId);
                        System.out.println("Found match details: " + match.getDetails());
                        break;

                    case MenuOptions.SUB_UPDATE:
                        System.out.print("Enter targeted student profile context ID: ");
                        String upId = scanner.nextLine();
                        studentService.getStudentById(upId);

                        System.out.print("Enter new revised Full Name: ");
                        String upName = scanner.nextLine();
                        System.out.print("Enter new revised Email Address: ");
                        String upEmail = scanner.nextLine();
                        System.out.print("Enter new revised Department: ");
                        String upDept = scanner.nextLine();

                        studentService.updateStudent(upId, upName, upEmail, upDept);
                        System.out.println("Student record processed and saved securely.");
                        break;

                    case MenuOptions.SUB_DELETE:
                        System.out.print("Enter Target Student Profile Deletion lookup target ID: ");
                        String delId = scanner.nextLine();
                        studentService.removeStudent(delId);
                        System.out.println("Student record deleted from system logs successfully.");
                        break;

                    case MenuOptions.SUB_BACK:
                        insideLoop = false;
                        break;

                    default:
                        System.out.println("Menu route index selected does not exist.");
                }
            } catch (EntityNotFoundException e) {
                System.out.println("[ERROR] Record processing failure: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println("[ERROR] Structural parameters failed criteria: " + e.getMessage());
            }
        }
    }

    private static void handleCourseMenu() {
        boolean insideLoop = true;
        while (insideLoop) {
            System.out.println("\n-- Course Management Submenu --");
            System.out.println("1. Add New Course Offering");
            System.out.println("2. View All Available Courses");
            System.out.println("3. Find Course by ID");
            System.out.println("4. Remove Course Listing");
            System.out.println("5. Return to Main Menu");
            System.out.print("Choose action: ");

            int action = readIntegerInput();
            try {
                switch (action) {
                    case MenuOptions.COR_ADD:
                        System.out.print("Enter New Class Title: ");
                        String cName = scanner.nextLine();
                        System.out.print("Enter Total Class Term Duration (in complete weeks): ");
                        int weeks = readIntegerInput();

                        Course course = courseService.addCourse(cName, weeks);
                        System.out.println("Success! Created: " + course);
                        break;

                    case MenuOptions.COR_VIEW_ALL:
                        List<Course> courses = courseService.listAllCourses();
                        if (courses.isEmpty()) {
                            System.out.println("No configured catalog matrices stored inside catalog.");
                        } else {
                            System.out.println("\n--- Catalog Course Summary ---");
                            for (Course c : courses) {
                                System.out.println(c);
                            }
                        }
                        break;

                    case MenuOptions.COR_FIND:
                        System.out.print("Enter target course ID: ");
                        String cid = scanner.nextLine();
                        Course matchCourse = courseService.getCourseById(cid);
                        System.out.println("Found match details: " + matchCourse);
                        break;

                    case MenuOptions.COR_DELETE:
                        System.out.print("Enter operational course removal code tracking index: ");
                        String delCid = scanner.nextLine();
                        courseService.removeCourse(delCid);
                        System.out.println("Course dropped out from active curriculum options registry.");
                        break;

                    case MenuOptions.COR_BACK:
                        insideLoop = false;
                        break;

                    default:
                        System.out.println("Invalid selection routing criteria index.");
                }
            } catch (EntityNotFoundException e) {
                System.out.println("[ERROR] Action aborted: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println("[ERROR] Input rules triggered mismatch block: " + e.getMessage());
            }
        }
    }

    private static void handleEnrollmentMenu() {
        boolean insideLoop = true;
        while (insideLoop) {
            System.out.println("\n-- Enrollment Operations Desk --");
            System.out.println("1. Register Student Inside Active Course Package");
            System.out.println("2. Audit All Active Enrolled Relationships");
            System.out.println("3. Look Up Historic Track Ledger via Student Profile ID");
            System.out.println("4. Modify Status Condition Parameters");
            System.out.println("5. Return to Main Menu");
            System.out.print("Choose execution process item index: ");

            int action = readIntegerInput();
            try {
                switch (action) {
                    case 1:
                        System.out.print("Identify Student ID requesting dynamic allocation context: ");
                        String sId = scanner.nextLine();
                        System.out.print("Identify Target Course Offering Catalog Lookup Key code: ");
                        String cId = scanner.nextLine();

                        Enrollment transaction = enrollmentService.enrollStudent(sId, cId);
                        System.out.println("Registration successfully booked: " + transaction);
                        break;

                    case 2:
                        List<Enrollment> list = enrollmentService.listAllEnrollments();
                        if (list.isEmpty()) {
                            System.out.println("Global registration map contains zero system transactions currently.");
                        } else {
                            System.out.println("\n--- Global Enrolled Ledger ---");
                            for (Enrollment e : list) {
                                System.out.println(e);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Provide specific target registration query tracking Student Key matching: ");
                        String findSid = scanner.nextLine();
                        List<Enrollment> matches = enrollmentService.getEnrollmentsByStudent(findSid);
                        if (matches.isEmpty()) {
                            System.out.println("No matching enrollment registrations found for that student.");
                        } else {
                            System.out.println("\n--- Record sheets matching profile identifier: " + findSid + " ---");
                            for (Enrollment e : matches) {
                                System.out.println(e);
                            }
                        }
                        break;

                    case 4:
                        System.out.print("Provide specific System Enrollment code key record string: ");
                        String targetEid = scanner.nextLine();
                        System.out.println("Select Status Updates options: 1. ENROLLED | 2. COMPLETED | 3. DROPPED");
                        System.out.print("Select index criteria change variant integer: ");
                        int statusChoice = readIntegerInput();

                        EnrollmentStatus statusToApply;
                        if (statusChoice == 1) statusToApply = EnrollmentStatus.ENROLLED;
                        else if (statusChoice == 2) statusToApply = EnrollmentStatus.COMPLETED;
                        else if (statusChoice == 3) statusToApply = EnrollmentStatus.DROPPED;
                        else throw new InvalidInputException("The selection mapped item parameter fails validation boundaries.");

                        enrollmentService.updateStatus(targetEid, statusToApply);
                        System.out.println("Change processed. Ledger state was altered explicitly.");
                        break;

                    case 5:
                        insideLoop = false;
                        break;

                    default:
                        System.out.println("Input option selection choice route doesn't correlate to menu bounds.");
                }
            } catch (EntityNotFoundException e) {
                System.out.println("[ERROR] Ledger lookup failed: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println("[ERROR] Validation rules block: " + e.getMessage());
            }
        }
    }

    private static int readIntegerInput() {
        while (true) {
            try {
                String inputLine = scanner.nextLine();
                return Integer.parseInt(inputLine.trim());
            } catch (NumberFormatException nfe) {
                System.out.print("Input parsing error. Please enter a valid integer choice value: ");
            }
        }
    }
}