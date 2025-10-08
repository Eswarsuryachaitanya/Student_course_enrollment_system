package com.example.studentcourseenrollment.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	 private String title;
	 private String instructor;
	 @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
	 @JsonManagedReference
	 private List<Enrollment> enrollments;
}
