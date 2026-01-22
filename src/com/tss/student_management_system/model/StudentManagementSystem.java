package com.tss.student_management_system.model;

import com.tss.student_management_system.model.templates.CourseTemplate;
import com.tss.student_management_system.model.Constants.*;

import static com.tss.student_management_system.model.Constants.*;

public class StudentManagementSystem {

    private int studentListSize;
    private int courseTemplateListSize;

    public final String systemName;
    public final Student[] studentList;
    public final CourseTemplate[] courseTemplateList;

    public StudentManagementSystem(String name){
        systemName = name;
        this.studentList = new Student[getMaxStudent()];
        this.courseTemplateList = new CourseTemplate[getMaxCourseTemplate()];
    }

    // Only Getters - Setters Below
    public int getStudentListSize() {
        return studentListSize;
    }

    public void setStudentListSize(int studentListSize) {
        this.studentListSize = studentListSize;
    }

    public int getCourseTemplateListSize() {
        return courseTemplateListSize;
    }

    public void setCourseTemplateListSize(int courseTemplateListSize) {
        this.courseTemplateListSize = courseTemplateListSize;
    }
}
