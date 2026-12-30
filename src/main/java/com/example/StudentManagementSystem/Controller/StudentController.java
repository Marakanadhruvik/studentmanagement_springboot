package com.example.StudentManagementSystem.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.StudentManagementSystem.Entity.Student;
import com.example.StudentManagementSystem.Service.StudentService;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // 1. List all students
    @GetMapping
    public String getAllStudents(Model model) {
        model.addAttribute("students", service.getAllStudents());
        return "students"; 
    }

    // 2. Show Add Student Form
    @GetMapping("/add")
    public String addStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    // 3. Process Add Student
    @PostMapping
    public String addStudent(@ModelAttribute("student") Student student) {
        service.addStudent(student);
        return "redirect:/students";
    }

    // 4. Show Update Form
    @GetMapping("/update/{id}")
    public String updateStudentForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("student", service.getStudentById(id));
        return "update-student";
    }

    // 5. Process Update
    @PostMapping("/{id}")
    public String editStudent(@PathVariable Long id, @ModelAttribute("student") Student student) {
        // Get existing student from database
        Student existingStudent = service.getStudentById(id);

        // Update the fields
        existingStudent.setfName(student.getfName());
        existingStudent.setlName(student.getlName());
        existingStudent.setEmail(student.getEmail());

        service.updateStudent(existingStudent);
        return "redirect:/students";
    }

    // 6. Delete Student (POST for safety)
    @PostMapping("/remove/{id}")
    public String deleteStudent(@PathVariable("id") Long id) {
        service.deleteStudent(id);
        return "redirect:/students";
    }
    
    // 7. Search Students
   @GetMapping("/search")
    public String searchStudents(@RequestParam("keyword") String keyword, Model model) {
        model.addAttribute("students", service.searchStudents(keyword));
        return "students";
    }
   
    
}