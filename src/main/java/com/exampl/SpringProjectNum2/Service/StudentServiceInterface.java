package com.exampl.SpringProjectNum2.Service;

import com.exampl.SpringProjectNum2.Entity.Student;

import java.util.List;

public interface StudentServiceInterface {

    Student addStudent(Student student);

    List<Student> getAllStudents();

    String softDelete(int id);

    Student updateStudent(int id, Student updatedStudent);

    List<Student> getStudentsByStatus(String statusStr);

}
