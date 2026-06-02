package com.example.Relation1_ex.Repository;

import com.example.Relation1_ex.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {

    Student findStudentById(Integer studentId);
}
