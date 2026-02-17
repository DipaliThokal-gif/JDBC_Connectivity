package com.app;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.model.Student;
import com.service.StudentService;
import com.service.StudentServiceImpl;
import com.utility.DBUtility;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;

        System.out.println("========== DATABASE SELECTION ==========");
        System.out.println("Press 1 for MYSQL  |  Press 2 for POSTGRES");
        System.out.print("Enter your choice: ");
        option = scanner.nextInt();

        String dbname = (option == 1) ? "mysql" : "postgres";

        // Initialize DB connection
        DBUtility.getInstance().getDBConnection(dbname);

        StudentService service = new StudentServiceImpl();

        while (true) {
            System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student By ID");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1: // Add Student
                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Student Marks: ");
                    float marks = scanner.nextFloat();

                    Student newStudent = new Student(id, name, marks);
                    if (service.addStudent(newStudent))
                        System.out.println("✅ Student added successfully!");
                    else
                        System.out.println("❌ Failed to add student!");
                    break;

                case 2: // Update Student
                    System.out.print("Enter Student ID to update: ");
                    int uid = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter New Name: ");
                    String uname = scanner.nextLine();

                    System.out.print("Enter New Marks: ");
                    float umarks = scanner.nextFloat();

                    Student updateStudent = new Student(uid, uname, umarks);
                    if (service.modifyStudent(updateStudent))
                        System.out.println("✅ Student updated successfully!");
                    else
                        System.out.println("❌ Student not found or update failed!");
                    break;

                case 3: // Delete Student
                    System.out.print("Enter Student ID to delete: ");
                    int did = scanner.nextInt();
                    if (service.removeStudent(did))
                        System.out.println("✅ Student deleted successfully!");
                    else
                        System.out.println("❌ Failed to delete student!");
                    break;

                case 4: // Search Student by ID
                    System.out.print("Enter Student ID to search: ");
                    int sid = scanner.nextInt();
                    Student found = service.findById(sid);
                    if (found != null) {
                        System.out.println("✅ Student Found: " + found);
                    } else {
                        System.out.println("❌ No student found with ID: " + sid);
                    }
                    break;

                case 5: // Display All Students
                    List<Student> list = service.retrieveAllStudents();
                    if (list.isEmpty()) {
                        System.out.println("❌ No records found!");
                    } else {
                        printStudentList(list);
                    }
                    break;

                case 6:
                    System.out.println("👋 Exiting program... Goodbye!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("⚠️ Invalid choice! Please try again.");
            }
        }
    }

    public static void printStudentList(List<Student> list) {
        System.out.println("\n=====================================");
        System.out.println("ID\t\tNAME\t\tMARKS");
        System.out.println("=====================================");
        Iterator<Student> itr = list.iterator();
        while (itr.hasNext()) {
            Student s = itr.next();
            System.out.printf("%-8d %-15s %-8.2f%n", s.getId(), s.getName(), s.getMarks());
        }
        System.out.println("=====================================");
    }
}
