package com.tss.student_management_system.model;

import com.tss.student_management_system.model.templates.CourseTemplate;

public class Course {
    private final CourseTemplate template;
    private double pendingFees;

    public Course(CourseTemplate template){
        this.template = template;
        this.pendingFees = template.getFee();
    }

    // Only Getters - Setters below
    public CourseTemplate getTemplate(){
        return template;
    }

    public double getPendingFees(){
        return pendingFees;
    }

    public void setPendingFees(double pendingFees){
        this.pendingFees = pendingFees;
    }
}
