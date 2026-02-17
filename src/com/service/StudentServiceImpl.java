package com.service;

import java.util.List;
import java.util.List;


import com.dao.StudentDAO;
import com.dao.StudentDAOImpl;
import com.exception.ServiceException;
import com.model.Student;


public class StudentServiceImpl implements StudentService {


    StudentDAO dao = new StudentDAOImpl();


    @Override
    public boolean addStudent(Student student) {
        boolean res = false;
        try {
            res = dao.saveStudent(student) > 0;
        } catch (Exception e) {
            throw new ServiceException("Not Add record", e);
        }
        return res;


    }


    // Update Below API with StudentException
    @Override
    public boolean modifyStudent(Student student) {
        return dao.updateStudent(student) > 0;
    }


    @Override
    public boolean removeStudent(int id) {
        return dao.deleteStudent(id) > 0;
    }


    @Override
    public Student findById(int id) {
        return dao.getStudentById(id);
    }


    @Override
    public List<Student> retrieveAllStudents() {
        return dao.getAllStudents();
    }


}








