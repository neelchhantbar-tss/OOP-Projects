package com.tss.student_management_system.model;

import com.tss.student_management_system.service.CourseService;
import com.tss.student_management_system.service.StudentManagementSystemService;
import com.tss.student_management_system.service.StudentService;

import java.util.Scanner;

public class Constants {
    private static final int maxStudent = 10;
    private static final int maxCourseTemplate = 5;
    private static final int maxCoursePerStudent = 3;

    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final Scanner sc = new Scanner(System.in);

    public static final StudentService studentService = new StudentService();
    public static final CourseService courseService = new CourseService();
    public static final StudentManagementSystemService studentManagementSystemService = new StudentManagementSystemService();

    // Only Getters - Setters Below
    public static int getMaxStudent(){
        return maxStudent;
    }

    public static int getMaxCourseTemplate(){
        return maxCourseTemplate;
    }

    public static int getMaxCoursePerStudent(){
        return maxCoursePerStudent;
    }
}
