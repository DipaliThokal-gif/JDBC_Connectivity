package com.service;

import java.util.List;


import com.model.Student;


public interface StudentService {
   
    boolean addStudent(Student student);
    boolean modifyStudent(Student student);
    boolean removeStudent(int id);
    Student findById(int id);
    List<Student> retrieveAllStudents();


}
