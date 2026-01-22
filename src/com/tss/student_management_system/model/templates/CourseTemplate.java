package com.tss.student_management_system.model.templates;

import com.tss.student_management_system.model.Course;

public class CourseTemplate {
    private static int newId = 1;

    private final int id;
    private final double durationInMonths;
    private final String name;
    private final double fee;

    public CourseTemplate(double durationInMonths, String name, double fee){
        this.id = newId++;
        this.durationInMonths = durationInMonths;
        this.name = name;
        this.fee = fee;
    }

    // Only Getters Below
    public double getDurationInMonths() {
        return durationInMonths;
    }

    public String getName() {
        return name;
    }

    public double getFee() {
        return fee;
    }

    public int getId() {
        return id;
    }
}
