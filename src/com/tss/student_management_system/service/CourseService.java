package com.tss.student_management_system.service;

import com.tss.student_management_system.model.Course;

public class CourseService {
    public boolean payFees(Course course, double amount){
        double pendingFees = course.getPendingFees();

        if(pendingFees < amount){
            return false;
        }

        course.setPendingFees(pendingFees-amount);
        return true;
    }

    // Only Display Methods Below
    public static void displayHeading(){
        System.out.printf("%-5s %-15s %-20s %-20s %-10s%n", "id", "Name", "Duration", "Initial Fees", "Pending Fees");
    }
    public void display(Course course) {
        System.out.printf("%-5d %-15s %-20s %-20s %-10s%n", course.getTemplate().getId(), course.getTemplate().getName(), (course.getTemplate().getDurationInMonths()) + " Months.", course.getTemplate().getFee(), course.getPendingFees());
    }

}
