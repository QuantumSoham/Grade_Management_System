package com.gradetracker.main;

import com.gradetracker.models.Student;
import com.gradetracker.services.*;
import com.gradetracker.exceptions.*;
import java.util.*;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static StudentService studentService = new StudentService();
    private static GradeService gradeService = new GradeService(studentService);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Student Grade Tracker ===");
            System.out.println("1. Add Student");
            System.out.println("2. Add Grade");
            System.out.println("3. View All Students");
            System.out.println("4. Delete Student");
            System.out.println("5. Generate Report");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> addGrade();
                    case 3 -> viewAll();
                    case 4 -> deleteStudent();
                    case 5 -> gradeService.printReport();
                    case 0 -> {
                        System.out.println("Exiting...");
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (StudentNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        studentService.addStudent(new Student(id, name));
        System.out.println("✅ Student added successfully!");
    }

    private static void addGrade() throws StudentNotFoundException {
        System.out.print("Enter student ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter subject: ");
        String sub = sc.nextLine();
        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        gradeService.addGrade(id, sub, marks);
        System.out.println("✅ Grade added!");
    }

    private static void viewAll() {
        List<Student> all = studentService.getAllStudents();
        if (all.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        all.forEach(System.out::println);
    }

    private static void deleteStudent() throws StudentNotFoundException {
        System.out.print("Enter student ID to delete: ");
        int id = sc.nextInt();
        studentService.removeStudent(id);
        System.out.println("✅ Student removed!");
    }
}
