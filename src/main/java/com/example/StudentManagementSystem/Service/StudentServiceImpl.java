package com.example.StudentManagementSystem.Service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.StudentManagementSystem.Entity.Student;
import com.example.StudentManagementSystem.repository.StudentRepository;

@Service // letting it to be known as a service
public class StudentServiceImpl implements StudentService {
    // service implementation of StudentService

    // adding dependency injection of repository
    private final StudentRepository studentRepository;
    // constructor based injection
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll(); //findAll() returns list of the <Entity>
    }
    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
    }

    @Override
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Long id) {
         studentRepository.deleteById(id);
    }

    @Override
    public Student updateStudent(Student student) { // edit and update student if exist otherwise add new
        return studentRepository.save(student);
    }


    @Override
    public List<Student> searchStudents(String keyword) {
        return studentRepository.findByFNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword);
        // This method will search for students whose first name or email contains the keyword (case-insensitive)
    }
}
