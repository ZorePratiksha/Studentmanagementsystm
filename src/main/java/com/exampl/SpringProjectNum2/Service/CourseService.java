package com.exampl.SpringProjectNum2.Service;

import com.exampl.SpringProjectNum2.Entity.Student;
import com.exampl.SpringProjectNum2.Entity.StudentCourse;
import com.exampl.SpringProjectNum2.Repository.CourseRepository;
import com.exampl.SpringProjectNum2.Repository.StudentRepository;
import jakarta.persistence.Column;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CourseService {


    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    //  Add Course with Validations
    public StudentCourse addCourse(StudentCourse course) {

        // Validation 1: courseName must not be null/empty
        //
        if (course.getCourseName() == null || course.getCourseName().isBlank()) {
            throw new RuntimeException("Course name cannot be empty");
        }

        // Validation 2: Student object must exist
        if (course.getStudent() == null) {
            throw new RuntimeException("Student object missing in request body");
        }

        // Validation 3: Student ID must be valid (>0)
        int studentId = course.getStudent().getId();

        if (studentId <= 0) {
            throw new RuntimeException("Student ID must be greater than 0");
        }

        // Validation 4: Student must exist in DB
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with ID: " + studentId)
                );

        // Attach student
        course.setStudent(student);

        // Save course
        return courseRepository.save(course);
    }

    // Get All Courses
    public List<StudentCourse> getAllCourses() {
        return courseRepository.findAll();
    }

    // Update Course
    public StudentCourse updateCourse(Long id, StudentCourse updatedCourse) {


        StudentCourse course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with ID: " + id));

        if (updatedCourse.getCourseName() == null || updatedCourse.getCourseName().isBlank()) {
            throw new RuntimeException("Course name cannot be empty");
        }

        course.setCourseName(updatedCourse.getCourseName());

        return courseRepository.save(course);
    }

}
