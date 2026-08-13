package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.entity.StudentEntity;
import com.example.studentmanagementsystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {


    @Autowired
    private StudentService studentService;

    // Create a new student
    @PostMapping
    public StudentEntity createStudent(@RequestBody StudentEntity studentEntity) {
        return studentService.saveStudent(studentEntity);
    }

    // Get all studnets
    @GetMapping
    public List<StudentEntity> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentEntity> getStudentByID(@PathVariable Long id) {
        StudentEntity existStudent = studentService.getStudentById(id);
        return ResponseEntity.ok(existStudent);
    }

    // Update student information
    @PutMapping("/{id}")
    public ResponseEntity<StudentEntity> updateStudent(@PathVariable Long id, @RequestBody StudentEntity studentInformation) {
        StudentEntity updatedStudent = studentService.updateStudent(id, studentInformation);
        return ResponseEntity.ok(updatedStudent);
    }

    // Delete a student entry
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully with id: " + id);
    }
}

