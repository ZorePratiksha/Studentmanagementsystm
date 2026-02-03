package com.exampl.SpringProjectNum2.Repository;

import com.exampl.SpringProjectNum2.Entity.Student;
import com.exampl.SpringProjectNum2.Entity.StudentCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<StudentCourse,Long> {

}
