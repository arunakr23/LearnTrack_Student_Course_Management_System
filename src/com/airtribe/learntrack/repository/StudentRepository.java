package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.airtribe.learntrack.entity.Student;

public class StudentRepository {
   
    private final List<Student> students = new ArrayList<>();

    // Add new student
    public void add(Student student) {
        students.add(student);
    }

    // View all students
    public List<Student> getAll() {
        return students;
    }

    // Search student by ID
    public Optional<Student> findById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst();
    }

    // Deactivate a student
    public void remove(Student student) {
        students.remove(student);
    }
}
