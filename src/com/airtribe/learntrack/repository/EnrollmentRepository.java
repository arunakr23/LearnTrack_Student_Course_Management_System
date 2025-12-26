package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.airtribe.learntrack.entity.Enrollment;

public class EnrollmentRepository {
    private final List<Enrollment> enrollments = new ArrayList<>();

    // Add enrollment
    public void add(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    // View all enrollments
    public List<Enrollment> getAll() {
        return enrollments;
    }

    // Find enrollment by ID
    public Optional<Enrollment> findById(int id) {
        return enrollments.stream().filter(e -> e.getId() == id).findFirst();
    }

    // Find enrollments for a student
    public List<Enrollment> findByStudentId(int studentId) {
        return enrollments.stream().filter(e -> e.getStudentId() == studentId).collect(Collectors.toList());
    }

    // Find enrollments for a course
    public List<Enrollment> findByCourseId(int courseId) {
        return enrollments.stream().filter(e -> e.getCourseId() == courseId).collect(Collectors.toList());
    }

    // Remove an enrollment
    public void remove(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }
}
