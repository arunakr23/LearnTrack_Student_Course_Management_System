# LearnTrack – Student & Course Management System

## Project Description:

LearnTrack is a **console-based Student and Course Management System** developed using Core Java.  
The project focuses on **Java fundamentals** such as object-oriented programming, collections, exception handling, and menu-driven console applications.

All data is stored in memory using **ArrayList**. No database or file storage is required.

---

## Features of the Project:

### Student Management
- Add a new student
- View all students
- Search student by ID
- Deactivate a student

### Course Management
- Add new courses
- View all courses
- Activate a course
- Deactivate a course

### Enrollment Management
- Enroll a student in a course
- View enrollments for a student
- Update enrollment status

---

## Class Diagram

```md
======================
        ENTITY
======================

+----------------------+
|       Person         |
+----------------------+
| id : int             |
| firstName : String   |
| lastName : String    |
| email : String       |
+----------------------+
| getDisplayName()     |
+----------------------+
          ▲
          |
+----------------------+
|       Student        |
+----------------------+
| batch : String       |
| active : boolean     |
+----------------------+

+-----------------------+
|        Course         |
+-----------------------+
| id : int              |
| courseName : String   |
| description : String  |
| durationInWeeks : int |
| active : boolean      |
+-----------------------+

+-----------------------------+
|      Enrollment             |
+-----------------------------+
| id : int                    |
| studentId : int             |
| courseId : int              |
| enrollmentDate : LocalDate  |         
| status : EnrollmentStatus   |
+-----------------------------+

======================
      ENUMS
======================

+----------------------+
|     CourseStatus     |
+----------------------+
| ACTIVE               |            
| CANCELLED            |
+----------------------+

+----------------------+
|  EnrollmentStatus    |
+----------------------+
| ACTIVE               |
| COMPLETED            |
| CANCELLED            |
+----------------------+

======================
    REPOSITORIES
======================

+--------------------------+
|    StudentRepository     |
+--------------------------+
| courses : List<Students> |
+--------------------------+
| add(students)            |
| getAll()                 |
| findById(id)             |
| remove(student)          |
+--------------------------+

+------------------------+
|  CourseRepository      |
+------------------------+
| courses : List<Course> |
+------------------------+
| add(course)            |
| getAll()               |
| findById(id)           |
| remove(course)         |
+------------------------+

+-----------------------------+
|    EnrollmentRepository     |
+-----------------------------+
| courses : List<Enrollments> |
+-----------------------------+
| add(enrollment)             |
| getAll()                    |        
| findByStudent(id)           |
| findById(id)                |
|  findByCourse(id)           |
| remove(course)              |
+-----------------------------+

======================
      SERVICES
======================

+----------------------+
|   StudentService     |
+----------------------+
| addStudent()         |
| getAllStudents()     |
| findStudentById()    |
| deactivateStudent()  |
|  activateStudent()   | 
+----------------------+

+----------------------+
| CourseService        |
+----------------------+
| addCourse()          |
| listCourses()        |
|  findStudentById()   |
| activateCourse()     |
| deactivateCourse()   |
+----------------------+

+---------------------------+
| EnrollmentService         |
+---------------------------+
| enrollStudent()           |
| getEnrollmentsByStudent() |
| updateEnrollmentStatus()  |
+---------------------------+

======================
        UTIL
======================

+----------------------+
|     IdGenerator      |
+----------------------+
| studentIdCounter     |
| courseIdCounter      |
| enrollmentIdCounter  |
| getNextStudentId()   |
| getNextCourseId()    |
| getNextEnrollmentId()|
+----------------------+

======================
     EXCEPTIONS
======================

+-----------------------------+
| EntityNotFoundException     |
+-----------------------------+
| message : String            |
+-----------------------------+

+-----------------------------+
| InvalidInputException       |
+-----------------------------+
| message : String            |
+-----------------------------+
```

## How to compile and run:

From the project root directory, run the following commands in terminal:

```java
Step 1: Compile all Java files using the below command
javac -d bin -sourcepath src src/com/airtribe/learntrack/Main.java

Step 2: Run all Java files using the below command
java -cp bin com.airtribe.learntrack.Main
```

