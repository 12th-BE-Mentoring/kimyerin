package com.example.demo.student.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String gender;
    private String mbti;

    public Student(String name, String gender, String mbti) {
        this.name = name;
        this.gender = gender;
        this.mbti = mbti;
    }

    public Student() {

    }

    public void introduce() {
        System.out.println("저는 " + name + "입니다.");
    }

}