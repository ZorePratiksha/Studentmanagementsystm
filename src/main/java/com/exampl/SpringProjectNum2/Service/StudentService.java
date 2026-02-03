package com.exampl.SpringProjectNum2.Service;

import com.exampl.SpringProjectNum2.Entity.Student;
import com.exampl.SpringProjectNum2.Enum.StudentStatus;
import com.exampl.SpringProjectNum2.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService implements StudentServiceInterface {

    @Autowired
    private StudentRepository repository;

    public Student getStudentWithCourses(int id) {
        return repository.findById(id).orElse(null);
    }

    // Add Student
    @Override
    public Student addStudent(Student student) {
        student.setStatus(StudentStatus.PENDING);
        student.setActive(false);
        student.setDeleted(false);
        return repository.save(student);
    }

    //  Fetch All Students (Not Deleted)
    @Override
    public List<Student> getAllStudents() {
        return repository.findByDeletedFalse();
    }

    //  Soft Delete Student
    @Override
    public String softDelete(int id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setDeleted(true);   // only boolean column
        student.setActive(false);

        repository.save(student);

        return "Student Soft Deleted Successfully";
    }


    //  Update Student By ID
    @Override
    public Student updateStudent(int id, Student updatedStudent) {

        // Step 1: Find existing student
        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        // Step 2: Update Name
        if (updatedStudent.getName() != null && !updatedStudent.getName().isEmpty()) {
            student.setName(updatedStudent.getName());
        }

        // Step 3: Update Age
        if (updatedStudent.getAge() > 0) {
            student.setAge(updatedStudent.getAge());
        }

        // Step 4: Update Company Name
        if (updatedStudent.getCompanyname() != null && !updatedStudent.getCompanyname().isEmpty()) {
            student.setCompanyname(updatedStudent.getCompanyname());
        }

        // Step 5: Update Status
        if (updatedStudent.getStatus() != null) {
            student.setStatus(updatedStudent.getStatus());

            // Active true only when COMPLETED
            if (updatedStudent.getStatus() == StudentStatus.COMPLETED) {
                student.setActive(true);
            } else {
                student.setActive(false);
            }
        }

        // Step 6: Save updated student
        return repository.save(student);
    }


    @Override
    public List<Student> getStudentsByStatus(String statusStr) {
        return null;
    }
}