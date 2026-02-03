package com.exampl.SpringProjectNum2.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name="student_courses")
public class StudentCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long courseId;

    private String courseName;




    // Many courses → One student
    @ManyToOne
    @JoinColumn(name="student_id")
    @JsonBackReference
    private Student student;

    public StudentCourse() {}

    // Getter Setter
    public long getCourseId() { return courseId; }
    public void setCourseId(long courseId) { this.courseId = courseId; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
}
