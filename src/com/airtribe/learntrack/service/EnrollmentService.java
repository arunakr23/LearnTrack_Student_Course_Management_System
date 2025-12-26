package com.airtribe.learntrack.service;

import java.util.List;
import java.util.Optional;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepo;
    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public EnrollmentService(EnrollmentRepository enrollmentRepo,
                             StudentRepository studentRepo,
                             CourseRepository courseRepo) {
        this.enrollmentRepo = enrollmentRepo;
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    // Enroll student in course
    public void enrollStudent(int studentId, int courseId) throws EntityNotFoundException {
        Optional<Student> studentOpt = studentRepo.findById(studentId);
        if (studentOpt.isEmpty()) throw new EntityNotFoundException("Student not found.");

        Optional<Course> courseOpt = courseRepo.findById(courseId);
        if (courseOpt.isEmpty()) throw new EntityNotFoundException("Course not found.");

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextStudentId(),
                studentId,
                courseId,
                "ACTIVE"
        );

        enrollmentRepo.add(enrollment);
    }

    // View enrollments for a student
    public List<Enrollment> getEnrollmentsForStudent(int studentId) {
        return enrollmentRepo.findByStudentId(studentId);
    }

    // Update enrollment status: ACTIVE / COMPLETED / CANCELLED
    public void updateEnrollmentStatus(int enrollmentId, String newStatus) throws EntityNotFoundException {
        Optional<Enrollment> enrollmentOpt = enrollmentRepo.findById(enrollmentId);
        if (enrollmentOpt.isPresent()) {
            enrollmentOpt.get().setStatus(newStatus.toUpperCase());
        } else {
            throw new EntityNotFoundException("Enrollment not found.");
        }
    }

    // Optional: View all enrollments
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepo.getAll();
    }
}
