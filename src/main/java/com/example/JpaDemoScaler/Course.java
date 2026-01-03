package com.example.JpaDemoScaler;

import jakarta.persistence.*;

import java.util.List;
/*
  if we not use mappedBy, JPA will confuse which entity will be foregign key , so it will created new extra table called demo-course_student
 */
@Entity(name = "Demo-Course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    private List<Student> students;
}
