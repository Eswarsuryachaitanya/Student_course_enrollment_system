package com.example.studentcourseenrollment.controller;
import org.springframework.web.bind.annotation.*;
import com.example.studentcourseenrollment.entity.Student;
import com.example.studentcourseenrollment.repository.StudentRepository;
import java.util.List;
@RestController
@RequestMapping("/students")
@CrossOrigin(origins="https://localhost:3000")
public class StudentController {
		private final StudentRepository repo;
		public StudentController(StudentRepository repo) {
			this.repo=repo;
		}
		@PostMapping
		public Student addStudent(@RequestBody Student student) {
			return repo.save(student);
		}
		@GetMapping
		public List<Student> getAllStudents(){
			return repo.findAll();
		}
}
