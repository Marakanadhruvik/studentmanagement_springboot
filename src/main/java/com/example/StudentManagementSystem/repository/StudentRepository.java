package com.example.StudentManagementSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.StudentManagementSystem.Entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
   
    List<Student>findByFNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String fname, String email);
}