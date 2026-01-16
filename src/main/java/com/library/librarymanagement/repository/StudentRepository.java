package com.library.librarymanagement.repository;

import com.library.librarymanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

//JPA repository consist the model or object and its id --> JpaRepository<Student,Integer>
public interface StudentRepository extends JpaRepository<Student,Integer> {

    Student findByMail (String mail);

}
