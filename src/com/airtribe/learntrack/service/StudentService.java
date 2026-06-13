package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.List;

public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String name, String email, String department) {
        InputValidator.validateString(name, "Student Name");
        InputValidator.validateEmail(email);
        InputValidator.validateString(department, "Department");

        String genericId = IdGenerator.generateStudentId();
        Student student = new Student(genericId, name, email, department);
        studentRepository.save(student);
        return student;
    }

    public Student getStudentById(String id) throws EntityNotFoundException {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student record with ID '" + id + "' could not be found.");
        }
        return student;
    }

    public List<Student> listAllStudents() {
        return studentRepository.findAll();
    }

    public void updateStudent(String id, String name, String email, String department) throws EntityNotFoundException {
        Student student = getStudentById(id);

        InputValidator.validateString(name, "Student Name");
        InputValidator.validateEmail(email);
        InputValidator.validateString(department, "Department");

        student.setName(name);
        student.setEmail(email);
        student.setDepartment(department);
    }

    public void removeStudent(String id) throws EntityNotFoundException {
        boolean removed = studentRepository.deleteById(id);
        if (!removed) {
            throw new EntityNotFoundException("Cannot delete. Student record with ID '" + id + "' could not be found.");
        }
    }
}