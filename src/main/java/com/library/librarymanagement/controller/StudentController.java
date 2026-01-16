package com.library.librarymanagement.controller;

import com.library.librarymanagement.dtos.StudentRequestDto;
import com.library.librarymanagement.dtos.StudentResponseDto;
import com.library.librarymanagement.model.Student;
import com.library.librarymanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
     StudentService service;

    @PostMapping("/add")
    public String addStudent(@RequestBody StudentRequestDto requestDto) throws ParseException{

        return service.addStudent(requestDto);
    }

    @GetMapping("/get/{id}")
    public Student findStudentById(@PathVariable int id){
        return service.findStudentById(id);
    }

    @GetMapping("/all")
    public List<Student> findAll(){
        return service.findAll();
    }

    @PutMapping("/update_mobile/{id}")
    public Student updateMobile(@RequestParam String mobile, @RequestParam int id){
        return service.updateMobile(mobile,id);
    }

    @GetMapping("/mail")
    public Student findByMail(@PathVariable String mail){
        return service.findByMail(mail);
    }

}
