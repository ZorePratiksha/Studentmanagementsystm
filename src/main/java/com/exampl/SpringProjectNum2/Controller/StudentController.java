package com.exampl.SpringProjectNum2.Controller;



import com.exampl.SpringProjectNum2.Entity.Student;
import com.exampl.SpringProjectNum2.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/students")
    public class StudentController {

        @Autowired
        private StudentService service;

        @PostMapping("/add")
        public Student addStudent(@RequestBody Student student) {
            return service.addStudent(student);
        }

        @GetMapping("/{id}")
        public Student gStudentCourses(@PathVariable int id){
            return service.getStudentWithCourses(id);
        }

        @GetMapping("/all")
        public List<Student> getAllStudents() {
            return service.getAllStudents();
        }

        //  Soft Delete
        @DeleteMapping("/delete/{id}")
        public String deleteStudent(@PathVariable int id) {
            return service.softDelete(id);
        }

        @PutMapping("/update/{id}")
        public Student updateStudent(@PathVariable int id,
                                     @RequestBody Student updatedStudent) {
            return service.updateStudent(id, updatedStudent);
        }

//    @PutMapping("/updateByName/{name}")
//    public Student updateByName(@PathVariable String name,
//                                @RequestBody Student updatedStudent) {
//        return service.updateStudentByName(name, updatedStudent);
//    }
//
//    @PutMapping("/updateByCompany/{companyname}")
//    public Student updateByCompany(@PathVariable String companyname,
//                                   @RequestBody Student updatedStudent) {
//        return service.updateStudentByCompany(companyname, updatedStudent);
//    }

        @GetMapping("/status")
        public List<Student> getByStatus(@RequestParam String status) {
            return service.getStudentsByStatus(status);
        }
    }


