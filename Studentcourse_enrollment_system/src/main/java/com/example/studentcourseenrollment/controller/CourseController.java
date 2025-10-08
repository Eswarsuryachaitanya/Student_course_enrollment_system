package com.example.studentcourseenrollment.controller;

import com.example.studentcourseenrollment.entity.Course;
import com.example.studentcourseenrollment.repository.CourseRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/courses")
@CrossOrigin(origins = "http://localhost:3000")
public class CourseController {

    private final CourseRepository repo;

    public CourseController(CourseRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        return repo.save(course);
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return repo.findAll();
    }
}

