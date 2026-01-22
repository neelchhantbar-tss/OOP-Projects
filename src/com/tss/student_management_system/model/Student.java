package com.tss.student_management_system.model;

public class Student {
    public static int newId = 1;

    private final int id;
    private final String name;
    private int studentCourseListSize;

    public final Course[] studentCourseList;

    public Student(String name){
        this.id = newId++;
        this.name = name;
        this.studentCourseListSize = 0;
        this.studentCourseList = new Course[3];
    }

    // Only Getters - Setters Below
    public int getStudentCourseListSize() {
        return studentCourseListSize;
    }

    public void setStudentCourseListSize(int studentCourseListSize) {
        this.studentCourseListSize = studentCourseListSize;
    }

    public String getName() {
        return name;
    }

    public int getId(){
        return id;
    }
}
