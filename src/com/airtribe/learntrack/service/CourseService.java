package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CourseService {

    private static List<Course> courses = new ArrayList<>();


    public static void addCourse() {
        System.out.print("Enter Course Name: ");
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        System.out.print("Enter course Name: ");
        String instructor = input.nextLine();
        System.out.print("Enter desc ");
        String desc = input.nextLine();
        System.out.print("Enter Duration (in weeks): ");
        String duration = input.nextLine();
        System.out.print("Is Active (true/false): ");
        boolean active = Boolean.parseBoolean(input.nextLine());
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, name, desc, duration, active);
        courses.add(course);
        System.out.println("Course added successfully!");
    }

    public static List<Course> viewAllCourses() {
        return new ArrayList<>(courses);
    }

    public static Course searchById(int id) {
        for (Course c : courses) {
            if (c.getId() == id) {
                System.out.println(c);
                return c;
            }
        }
        System.out.println("Course not found!");
        return null;
    }

    public static void changeActiveStatus() {

        System.out.print("Enter Course ID: ");
        Scanner input = new Scanner(System.in);
        int id;
        try {
            id = input.nextInt();
            input.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid ID! Enter number only.");
            return;
        }

        Course course = searchById(id);
        if (course != null) {
            System.out.print("Enter new status (true/false): ");
            boolean status = Boolean.parseBoolean(input.nextLine());
            course.setActive(status);
            System.out.println("Status updated!");
        }
    }


    public static void manageCourse() {
        System.out.println("1. Add a new Course");
        System.out.println("2. View all Course");
        System.out.println("4. Deactivate a student");
        System.out.println("0. Exit");
        System.out.println("Enter your choice: ");
        Scanner input = new Scanner(System.in);
        Integer choice;
        try {
            choice = Integer.parseInt(input.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid choice! Enter number only.");
            manageCourse();
            return;
        }

        switch (choice) {
            case 1:
                addCourse();
                manageCourse();
                break;
            case 2:
                System.out.println("All Courses:");
                System.out.println(viewAllCourses());
                manageCourse();
            case 3:
                System.out.println("Activate/Deactivate Course:");
                changeActiveStatus();
                manageCourse();
            case 0:
                System.out.println("Exiting the Course Service...");
                return;
        }
    }
}
