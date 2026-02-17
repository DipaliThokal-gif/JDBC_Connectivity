package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


import com.model.Student;
import com.utility.DBUtility;


public class StudentDAOImpl implements StudentDAO {


    @Override
    public int saveStudent(Student student) {
        String sql = "INSERT INTO student values(?,?,?)";
        int noOfRows = 0;
        try (Connection con = DBUtility.getInstance().getDBConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setFloat(3, student.getMarks());
            noOfRows = ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Failed To Add Student" + e);
        }


        return noOfRows;
    }


    @Override
    public int deleteStudent(int id) {
        String sql = "DELETE FROM student WHERE id=?";
        int noOfRows = 0;
        try (Connection con = DBUtility.getInstance().getDBConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);


            noOfRows = ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Failed To Add Student" + e);
        }


        return noOfRows;
    }


    @Override
    public int updateStudent(Student student) {
        String sql = "UPDATE STUDENT SET name=? , marks=? WHERE id=?";
        int noOfRows = 0;
        try (Connection con = DBUtility.getInstance().getDBConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, student.getName());
            ps.setFloat(2, student.getMarks());
            ps.setInt(3, student.getId());
            noOfRows = ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Failed To Add Student" + e);
        }


        return noOfRows;
    }


    @Override
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM student WHERE id=?";
        Student student = null;
        try (Connection con = DBUtility.getInstance().getDBConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                student = new Student(rs.getInt(1), rs.getString(2), rs.getFloat(3));
            }


        } catch (Exception e) {
            System.out.println("Failed To Add Student" + e);
        }


        return student;
    }


    @Override
    public List<Student> getAllStudents() {
        String sql = "SELECT * FROM student";
        List<Student> list = new ArrayList<Student>();
        Student student = null;
        try (Connection con = DBUtility.getInstance().getDBConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                student = new Student(rs.getInt(1), rs.getString(2), rs.getFloat(3));
                list.add(student);
            }


        } catch (Exception e) {
            System.out.println("Failed To Add Student" + e);
        }


        return list;
    }


}





