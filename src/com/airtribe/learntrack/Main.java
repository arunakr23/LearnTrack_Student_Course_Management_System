package com.airtribe.learntrack;

import java.util.List;
import java.util.Scanner;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

public class Main {
   public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Repositories - ArrayList used internally
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();
        EnrollmentRepository enrollmentRepo = new EnrollmentRepository();

        // Services
        StudentService studentService = new StudentService(studentRepo);
        CourseService courseService = new CourseService(courseRepo);
        EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepo, studentRepo, courseRepo);

        int choice;

        do {
            System.out.println("\n==== LearnTrack Menu ====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {

                    case 1 -> studentMenu(sc, studentService);
                    case 2 -> courseMenu(sc, courseService);
                    case 3 -> enrollmentMenu(sc, enrollmentService);
                    case 0 -> System.out.println("Exiting LearnTrack...");
                    default -> System.out.println("Invalid option! Try again.");
                }

              } catch (EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }

        }while (choice !=0);
            
        sc.close();
    } 


    //Student Menu
    private static void studentMenu(Scanner sc, StudentService studentService)
            throws EntityNotFoundException {

        System.out.println("\n================= STUDENT MANAGEMENT =================");
        System.out.println("1. Add a new Student");
        System.out.println("2. View all Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Deactivate a Student");
        System.out.print("Enter option: ");

        int option = sc.nextInt();
        sc.nextLine();

        switch (option) {
           
            case 1 -> {
                System.out.print("First Name: ");
                String firstName = sc.nextLine();
                System.out.print("Last Name: ");
                String lastName = sc.nextLine();
                System.out.print("Batch: ");
                String batch = sc.nextLine();

                Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, batch);
                studentService.addStudent(student);
                System.out.println("Student added successfully.");
            }

            case 2 -> studentService.listStudents();

            case 3 -> {
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();

                studentService.findStudentById(id)
                        .ifPresentOrElse(
                                s -> System.out.println(
                                        "ID: " + s.getId() +
                                        ", Name: " + s.getDisplayName() +
                                        ", Batch: " + s.getBatch() +
                                        ", Active: " + s.isActive()
                                ),
                                () -> System.out.println("Student not found.")
                        );
            }

            case 4 -> {
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                studentService.deactivateStudent(id);
                System.out.println("Student deactivated.");
            }

            default -> System.out.println("Invalid option!");
        }
    }
        
//Course Menu
private static void courseMenu(Scanner sc, CourseService courseService)
            throws EntityNotFoundException {

        System.out.println("\n================= Course Management =================");
        System.out.println("1. Add a new Course");
        System.out.println("2. View all Courses");
        System.out.println("3. Activate a Course");
        System.out.println("4. Deactivate a Course");
        System.out.print("Enter option: ");

        int option = sc.nextInt();
        sc.nextLine();

        switch (option) {

            case 1 -> {
                System.out.print("Course Name: ");
                String name = sc.nextLine();
                System.out.print("Duration (weeks): ");
                int weeks = sc.nextInt();

                Course course = new Course(IdGenerator.getNextCourseId(), name, "Course Description", weeks);
                courseService.addCourse(course);
                System.out.println("Course added successfully.");
            }

            case 2 -> courseService.listCourses();

            case 3 -> {
                System.out.print("Course ID: ");
                int id = sc.nextInt();
                courseService.activateCourse(id);
                System.out.println("Course activated.");
            }

            case 4 -> {
                System.out.print("Course ID: ");
                int id = sc.nextInt();
                courseService.deactivateCourse(id);
                System.out.println("Course deactivated.");
            }

            default -> System.out.println("Invalid option!");
        }
    }

    //Enrollment Menu
    private static void enrollmentMenu(Scanner sc, EnrollmentService enrollmentService)
            throws EntityNotFoundException {

        System.out.println("\n================= Enrollment Management =================");
        System.out.println("1. Enroll a Student in a Course");
        System.out.println("2. View Enrollments for a Student");
        System.out.println("3. Update Enrollment Status");
        System.out.print("Enter option: ");

        int option = sc.nextInt();
        sc.nextLine();

        switch (option) {

            case 1 -> {
                System.out.print("Student ID: ");
                int studentId = sc.nextInt();
                System.out.print("Course ID: ");
                int courseId = sc.nextInt();

                enrollmentService.enrollStudent(studentId, courseId);
                System.out.println("Student enrolled successfully.");
            }

            case 2 -> {
                System.out.print("Student ID: ");
                int studentId = sc.nextInt();

                List<Enrollment> enrollments =
                        enrollmentService.getEnrollmentsForStudent(studentId);

                if (enrollments.isEmpty()) {
                    System.out.println("No enrollments found.");
                } else {
                    for (Enrollment e : enrollments) {
                        System.out.println(e);
}

                }
            }

            case 3 -> {
                System.out.print("Enrollment ID: ");
                int enrollmentId = sc.nextInt();
                sc.nextLine();
                System.out.print("New Status (ACTIVE / COMPLETED / CANCELLED): ");
                String status = sc.nextLine();

                enrollmentService.updateEnrollmentStatus(enrollmentId, status);
                System.out.println("Enrollment status updated.");
            }

            default -> System.out.println("Invalid option!");
        }
    }
}

