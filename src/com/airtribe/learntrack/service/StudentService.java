package com.airtribe.learntrack.service;

import java.util.List;
import java.util.Optional;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;

public class StudentService {
    private final StudentRepository studentRepo;

    public StudentService(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    // Add a new student
    public void addStudent(Student student) {
        studentRepo.add(student);
    }

    // List all students
    public void listStudents() {
        List<Student> students = studentRepo.getAll();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                System.out.println("ID: " + s.getId() +
                        ", Name: " + s.getDisplayName() +
                        ", Batch: " + s.getBatch() +
                        ", Active: " + s.isActive());
            }
        }
    }

    // Find student by ID
    public Optional<Student> findStudentById(int id) {
        return studentRepo.findById(id);
    }

    // Deactivate student
    public void deactivateStudent(int id) throws EntityNotFoundException {
        Optional<Student> studentOpt = studentRepo.findById(id);
        if (studentOpt.isPresent()) {
            studentOpt.get().setActive(false);
        } else {
            throw new EntityNotFoundException("Student with ID " + id + " not found.");
        }
    }

    // Optional: Activate student
    public void activateStudent(int id) throws EntityNotFoundException {
        Optional<Student> studentOpt = studentRepo.findById(id);
        if (studentOpt.isPresent()) {
            studentOpt.get().setActive(true);
        } else {
            throw new EntityNotFoundException("Student with ID " + id + " not found.");
        }
    }
}
