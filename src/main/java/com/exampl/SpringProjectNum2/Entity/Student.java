package com.exampl.SpringProjectNum2.Entity;

import com.exampl.SpringProjectNum2.Enum.StudentStatus;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column
    private String name;
    @Column
    private int age;
    @Column
    private String companyname;

    // Active Column
    @Column
    private boolean active;

    //  Soft Delete Column
    @Column
    private boolean deleted;

    //  Status Column (Enum)
    @Enumerated(EnumType.STRING)
    private StudentStatus status;

    //one student have multiple courses
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)

    @JsonManagedReference //shows chil data (parent entity)
    private List<StudentCourse> courses;

    //  Default Constructor

    public Student() {
    }

    // ==========================
    //  Getter and Setter Methods
    // ==========================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCompanyname() {
        return companyname;
    }

    public void setCompanyname(String companyname) {
        this.companyname = companyname;
    }

    //  Active Getter Setter
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Deleted Getter Setter
    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    // Status Getter Setter
    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }
}
