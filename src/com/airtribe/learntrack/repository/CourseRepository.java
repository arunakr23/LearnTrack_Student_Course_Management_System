package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.airtribe.learntrack.entity.Course;

public class CourseRepository {
    
    private final List<Course> courses = new ArrayList<>();

    // Add a course
    public void add(Course course) {
        courses.add(course);
    }

    // View all courses
    public List<Course> getAll() {
        return courses;
    }

    // Search course by ID
    public Optional<Course> findById(int id) {
        return courses.stream().filter(c -> c.getId() == id).findFirst();
    }

    // Deactivate a course
    public void remove(Course course) {
        courses.remove(course);
    }
}
