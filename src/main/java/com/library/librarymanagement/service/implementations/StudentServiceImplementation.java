package com.library.librarymanagement.service.implementations;

import com.library.librarymanagement.dtos.StudentRequestDto;
import com.library.librarymanagement.dtos.StudentResponseDto;
import com.library.librarymanagement.enums.Status;
import com.library.librarymanagement.model.Card;
import com.library.librarymanagement.model.Student;
import com.library.librarymanagement.repository.StudentRepository;
import com.library.librarymanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class StudentServiceImplementation implements StudentService {

    @Autowired
    StudentRepository studentRepository;

    @Override
    public String addStudent(StudentRequestDto studentData) throws ParseException {
        Student student = new Student();
        student.setName(studentData.getStudentName());
        student.setAge(studentData.getAge());
        student.setDepartment(studentData.getDepartment());
        student.setMobileNum(studentData.getMobileNum());
        student.setMail(studentData.getMail());

        Card card = new Card();
        card.setCardStatus(Status.ACTIVATED);

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
         Date date = format.parse(LocalDate.now().plusYears(4).toString());
        card.setExpiryDate(date);
        card.setStudent(student);
        student.setCard(card);
        studentRepository.save(student);
        return "Student added successfully";
    }

   @Override
   public Student findStudentById(int id) {
        return studentRepository.findById(id).orElseThrow(() ->new RuntimeException("Student not found!"));
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student updateMobile(String mobile, int id) {
        Student student = studentRepository.findById(id).get();
        student.setMobileNum(mobile);
        studentRepository.save(student);
        return student;
    }

    @Override
    public Student findByMail(String mail) {
       return studentRepository.findByMail(mail);

    }


}
