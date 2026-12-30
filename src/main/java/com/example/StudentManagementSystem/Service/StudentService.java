package com.example.StudentManagementSystem.Service;

import java.util.List;

import com.example.StudentManagementSystem.Entity.Student;

@SuppressWarnings("all")
public interface StudentService {
    // a service interface layer to provide services to other for loose coupling
    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student addStudent(Student student);

    void deleteStudent(Long id);

    Student updateStudent(Student student);

    List<Student> searchStudents(String keyword);
    
}
