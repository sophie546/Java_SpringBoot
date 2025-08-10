package com.example.demo.model;

import jakarta.persistence.*;
import jdk.jfr.Enabled;

import java.util.List;

@Entity// to mark as creating for tables
public class UserProfile {

    @Id// primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)// auto increment
    private Long id;// to give id's to each row

    private String name;
    @ElementCollection
    private List<String> hobbies;
    private int age;

    public void setId(Long id) {
        id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setHobbies(List<String> hobbies) {
        this.hobbies = hobbies;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }
    public List<String> getHobbies() {
        return hobbies;
    }

    public int getAge() {
        return age;
    }

    public Long getId() {
        return id;
    }

}
