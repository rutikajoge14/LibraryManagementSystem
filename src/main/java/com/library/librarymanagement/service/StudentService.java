package com.library.librarymanagement.service;

import com.library.librarymanagement.dtos.StudentRequestDto;
import com.library.librarymanagement.dtos.StudentResponseDto;
import com.library.librarymanagement.model.Student;

import java.text.ParseException;
import java.util.List;

public interface StudentService {

    public String addStudent(StudentRequestDto studentData) throws ParseException;
    Student findStudentById(int id);
    List<Student> findAll();
    Student updateMobile(String mobile, int id);
    Student findByMail(String mail);
}
