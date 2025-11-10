package com.example.sms.model;
import java.time.LocalDate;
public class Student {private Integer id;private String name;private String email;private String course;private LocalDate dob;
 public Student(){} public Student(Integer id,String name,String email,String course,LocalDate dob){this.id=id;this.name=name;this.email=email;this.course=course;this.dob=dob;}
 public Student(String name,String email,String course,LocalDate dob){this(null,name,email,course,dob);}
 public Integer getId(){return id;} public void setId(Integer id){this.id=id;}
 public String getName(){return name;} public void setName(String name){this.name=name;}
 public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
 public String getCourse(){return course;} public void setCourse(String course){this.course=course;}
 public LocalDate getDob(){return dob;} public void setDob(LocalDate dob){this.dob=dob;}
}
