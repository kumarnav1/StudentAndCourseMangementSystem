package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {

    public static ArrayList<Student>  students = new ArrayList<>();

    public static void addNewStudent() {
        System.out.println("Let's add a new Student:");
        System.out.println("Enter Student's first name: ");
        Scanner input = new Scanner(System.in);
        String firstName = input.nextLine();
        System.out.println("Enter Student's last name: ");
        String lastName = input.nextLine();
        System.out.println("Enter Student's email: ");
        String email = input.nextLine();
        System.out.println("Enter Student's batch: ");
        String batch = input.nextLine();
        System.out.println("Enter Student's active status (true/false): ");
        Boolean active = input.nextLine().equals("true");
        Integer id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email,  batch, active);
        StudentService.students.add(student);
        System.out.println("Student added successfully!");
    }

    public static ArrayList<Student> viewAllStudents() {
        return students;
    }

    public static Student searchById(int id) throws EntityNotFoundException {
        for (Student student : students) {
            if (student.getId() == id) {
                System.out.println("Student found:");
                System.out.println(student);
                return student;
            }
        }
        throw new EntityNotFoundException("Student not found with ID: " + id);
    }

    public static void changeActiveStatus() {
        System.out.println("Enter Student ID to change active status:");
        Scanner input = new Scanner(System.in);
        int id = input.nextInt();
        Student student = StudentService.searchById(id);
        if (student != null) {
            System.out.println("Enter new active status (true/false): ");
            String activeStatus = input.nextLine();
            student.setActive(activeStatus.equals("true"));
            System.out.println("Active status changed successfully!");
        }
    }

    public static void manageStudent() {
        System.out.println("1. Add a new Student");
        System.out.println("2. View all Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Deactivate a student");
        System.out.println("0. Exit");
        System.out.println("Enter your choice: ");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();
        switch (choice) {
            case 1:
                addNewStudent();
                manageStudent();
            case 2:
                System.out.println("All Students:");
                System.out.println(students.toString());
                manageStudent();
            case 3:
                System.out.println("Enter Student ID to search:");
                searchById(input.nextInt());
                manageStudent();
            case 4:
                System.out.println("Activate/Deactivate Student:");
                changeActiveStatus();
                manageStudent();
            case 0:
                System.out.println("Exiting the program...");
                return;
        }
    }
}
