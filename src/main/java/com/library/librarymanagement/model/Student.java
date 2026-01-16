package com.library.librarymanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.library.librarymanagement.enums.Department;
import jakarta.persistence.*;

//JPA- Jakarta Persistence API
// JPA package name- Jakarta Persistence


@Entity
@Table (name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int stdId;

    private String name;

    private int age;

    @Enumerated(EnumType.STRING)
    private Department department;

    private String mobileNum;

    private String mail;

    @JsonIgnore

    //Cascade-> if student deleted, update then card will also automatically delete and updated
    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    Card card;


    //Getters and Setters
    public int getStdId() {
        return stdId;
    }

    public void setStdId(int stdId) {
        this.stdId = stdId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getMobileNum() {
        return mobileNum;
    }

    public void setMobileNum(String mobileNum) {
        this.mobileNum = mobileNum;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    //No arg constructor
    public Student() {
    }

    //arg constructor
    public Student(int stdId, String name, int age, Department department, String mobileNum, Card card,String mail) {
        this.stdId = stdId;
        this.name = name;
        this.age = age;
        this.department = department;
        this.mobileNum = mobileNum;
        this.card = card;
        this.mail = mail;
    }
}
