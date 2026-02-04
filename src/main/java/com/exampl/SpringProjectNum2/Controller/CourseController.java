package com.exampl.SpringProjectNum2.Controller;

import com.exampl.SpringProjectNum2.Entity.StudentCourse;
import com.exampl.SpringProjectNum2.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;


    // Add Course
    @PostMapping("/add")
    public StudentCourse addCourse(@RequestBody StudentCourse course) {
        return courseService.addCourse(course);
    }

    // Get All Courses
    @GetMapping("/all")
    public List
            <StudentCourse> getAllCourses() {
        return courseService.getAllCourses();
    }

    // Update Course
    @PutMapping("/update/{id}")
    public StudentCourse updateCourse(@PathVariable Long id,
                                      @RequestBody StudentCourse course) {
        return courseService.updateCourse(id, course);
    }
}
