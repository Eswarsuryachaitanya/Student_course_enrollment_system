package com.example.studentcourseenrollment.repository;
import com.example.studentcourseenrollment.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CourseRepository extends JpaRepository <Course, Long>{

}
