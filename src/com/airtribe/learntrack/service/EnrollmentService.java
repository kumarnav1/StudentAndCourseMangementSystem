package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class EnrollmentService {

    private static List<Enrollment> enrollments = new ArrayList<>();

    public static void addEnrollment() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        Integer studentId = input.nextInt();
        input.nextLine();
        System.out.print("Enter Course ID: ");
        Integer courseId = input.nextInt();
        input.nextLine();
        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment();
        enrollment.setId(id);
        enrollment.setStudentId(studentId);
        enrollment.setCourseId(courseId);
        enrollment.setEnrollmentDate(new Date());
        enrollment.setStatus(Enrollment.EnrollmentStatus.ACTIVE);
        enrollments.add(enrollment);
        System.out.println("Enrollment added successfully!");
    }

    public static List<Enrollment> viewAllEnrollments() {
        return new ArrayList<>(enrollments);
    }

    public static Enrollment searchById(int id) {
        for (Enrollment e : enrollments) {
            if (e.getId().equals(id)) {
                System.out.println(e);
                return e;
            }
        }
        System.out.println("Enrollment not found!");
        return null;
    }

    public static void changeEnrollmentStatus() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Enrollment ID: ");
        int id = input.nextInt();
        input.nextLine();
        Enrollment enrollment = searchById(id);
        if (enrollment != null) {
            System.out.println("Select Status:");
            System.out.println("1. ACTIVE");
            System.out.println("2. COMPLETED");
            System.out.println("3. CANCELLED");
            int choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1:
                    enrollment.setStatus(Enrollment.EnrollmentStatus.ACTIVE);
                    break;
                case 2:
                    enrollment.setStatus(Enrollment.EnrollmentStatus.COMPLETED);
                    break;
                case 3:
                    enrollment.setStatus(Enrollment.EnrollmentStatus.CANCELLED);
                    break;
                default:
                    System.out.println("Invalid choice!");
                    return;
            }
            System.out.println("Status updated!");
        }
    }

    public static void manageEnrollment() {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Add Enrollment");
        System.out.println("2. View All Enrollments");
        System.out.println("3. Change Enrollment Status");
        System.out.println("0. Exit");

        System.out.println("Enter your choice: ");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                addEnrollment();
                manageEnrollment();
                break;
            case 2:
                System.out.println("All Enrollments:");
                System.out.println(viewAllEnrollments());
                manageEnrollment();
                break;
            case 3:
                changeEnrollmentStatus();
                manageEnrollment();
                break;
            case 0:
                System.out.println("Exiting Enrollment Service...");
                return;
        }
    }
}
