package com.example.studentcourseenrollment.controller;

import com.example.studentcourseenrollment.entity.*;
import com.example.studentcourseenrollment.repository.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/enrollments")
@CrossOrigin(origins = "http://localhost:3000") 
public class EnrollmentController {

    private final EnrollmentRepository enrollmentRepo;
    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public EnrollmentController(EnrollmentRepository enrollmentRepo,
                                StudentRepository studentRepo,
                                CourseRepository courseRepo) {
        this.enrollmentRepo = enrollmentRepo;
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    @PostMapping("/{studentId}/{courseId}")
    public Enrollment enrollStudent(@PathVariable Long studentId,
                                    @PathVariable Long courseId) {
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setJoinDate(LocalDate.now());

        return enrollmentRepo.save(enrollment);
    }

    // READ - Get all enrollments
    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepo.findAll();
    }

    // READ - Get enrollment by id
    @GetMapping("/{id}")
    public Enrollment getEnrollmentById(@PathVariable Long id) {
        return enrollmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
    }

    // UPDATE - Update enrollment (change course for student)
    @PutMapping("/{id}/{newCourseId}")
    public Enrollment updateEnrollment(@PathVariable Long id,
                                       @PathVariable Long newCourseId) {
        Enrollment enrollment = enrollmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        Course newCourse = courseRepo.findById(newCourseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        enrollment.setCourse(newCourse);
        enrollment.setJoinDate(LocalDate.now()); // update join date as well

        return enrollmentRepo.save(enrollment);
    }

    // DELETE - Delete enrollment
    @DeleteMapping("/{id}")
    public String deleteEnrollment(@PathVariable Long id) {
        Enrollment enrollment = enrollmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        enrollmentRepo.delete(enrollment);
        return "Enrollment deleted successfully!";
    }
}
