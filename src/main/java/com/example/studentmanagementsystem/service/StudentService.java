package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.entity.StudentEntity;
import com.example.studentmanagementsystem.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;
    
    public StudentEntity createStudent(StudentEntity studentEntity) {
        return studentRepository.save(studentEntity);
    }

    public List<StudentEntity> getAllStudents() {
        return studentRepository.findAll();
    }

    public StudentEntity getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id " + id));
    }

    public StudentEntity updateStudent(Long id, StudentEntity studentInformation) {
        StudentEntity existStudent = getStudentById(id);
        existStudent.setName(studentInformation.getName());
        existStudent.setAge(studentInformation.getAge());
        existStudent.setEmail(studentInformation.getEmail());
        existStudent.setAddress(studentInformation.getAddress());
        return studentRepository.save(existStudent);
    }

    public void deleteStudent(Long id) {
        StudentEntity existStudent = getStudentById(id);
        studentRepository.delete(existStudent);
    }
}
