package com.example.student_ms.service;

import com.example.student_ms.dto.StudentRequestDTO;
import com.example.student_ms.dto.StudentResponseDTO;
import java.util.List;

public interface StudentService {

    StudentResponseDTO createStudent(StudentRequestDTO request);

    StudentResponseDTO getStudentById(Long id);

    List<StudentResponseDTO> getAllStudents();

    StudentResponseDTO updateStudent(Long id, StudentRequestDTO request);

    void deleteStudent(Long id);
}
