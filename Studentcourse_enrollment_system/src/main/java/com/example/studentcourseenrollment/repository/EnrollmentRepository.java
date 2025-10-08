package com.example.studentcourseenrollment.repository;
import com.example.studentcourseenrollment.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EnrollmentRepository extends JpaRepository <Enrollment, Long>{

}
