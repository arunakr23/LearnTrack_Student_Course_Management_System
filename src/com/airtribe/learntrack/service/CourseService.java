package com.airtribe.learntrack.service;

import java.util.List;
import java.util.Optional;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;

public class CourseService {
    private final CourseRepository courseRepo;

    public CourseService(CourseRepository courseRepo) {
        this.courseRepo = courseRepo;
    }

    // Add new course
    public void addCourse(Course course) {
        courseRepo.add(course);
    }

    // View all courses
    public void listCourses() {
        List<Course> courses = courseRepo.getAll();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            for (Course c : courses) {
                System.out.println("ID: " + c.getId() +
                        ", Name: " + c.getCourseName() +
                        ", Duration: " + c.getDurationInWeeks() + " weeks" +
                        ", Active: " + c.isActive());
            }
        }
    }

    // Search course by ID
    public Optional<Course> findCourseById(int id) {
        return courseRepo.findById(id);
    }

    // Activate course
    public void activateCourse(int id) throws EntityNotFoundException {
        Optional<Course> courseOpt = courseRepo.findById(id);
        if (courseOpt.isPresent()) {
            courseOpt.get().setActive(true);
        } else {
            throw new EntityNotFoundException("Course with ID " + id + " not found.");
        }
    }

    // Deactivate course
    public void deactivateCourse(int id) throws EntityNotFoundException {
        Optional<Course> courseOpt = courseRepo.findById(id);
        if (courseOpt.isPresent()) {
            courseOpt.get().setActive(false);
        } else {
            throw new EntityNotFoundException("Course with ID " + id + " not found.");
        }
    }
}
