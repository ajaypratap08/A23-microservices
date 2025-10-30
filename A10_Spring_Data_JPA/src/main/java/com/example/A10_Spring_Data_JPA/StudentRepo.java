package com.example.A10_Spring_Data_JPA;

import com.example.A10_Spring_Data_JPA.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository <Student,Integer>{

    @Query("Select s from Student s where s.name = ?1")
    List<Student> findByName(String name);

    List<Student> findByMarksGreaterThan(int marks);
    List<Student> findByMarksLessThan(int marks);

    boolean findByMarks(int marks);
}
