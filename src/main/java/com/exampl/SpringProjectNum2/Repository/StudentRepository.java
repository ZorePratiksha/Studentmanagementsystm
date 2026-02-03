package com.exampl.SpringProjectNum2.Repository;



import com.exampl.SpringProjectNum2.Entity.Student;
import com.exampl.SpringProjectNum2.Enum.StudentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
    public interface StudentRepository extends JpaRepository<Student, Integer> {

        //  Only Not Deleted Students
        List<Student> findByDeletedFalse();

        Optional<Student> findByName(String name);

        List<Student> findAllByCompanyname(String companyname);

        List<Student> findByStatus(StudentStatus status);


    }


