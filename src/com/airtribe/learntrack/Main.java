package com.airtribe.learntrack;

import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello and welcome to Student and Course Management System!");
        while (true) {
            System.out.println();
            System.out.println("1. Manage Students");
            System.out.println("2. Mange Courses");
            System.out.println("3. Mange Enrollments");
            System.out.println("0. Exit");
            System.out.println("Enter your choice:");
            Scanner input = new Scanner(System.in);
            switch (input.nextInt()) {
                case 1:
                    StudentService.manageStudent();
                    break;
                case 2:
                    CourseService.manageCourse();
                    break;
                case 3:
                    EnrollmentService.manageEnrollment();
                    break;
                case 0:
                    System.out.println("Exiting the Main menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

}