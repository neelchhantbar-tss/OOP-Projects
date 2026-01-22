package com.tss.student_management_system.service;

import com.tss.student_management_system.model.Constants;
import com.tss.student_management_system.model.Course;
import com.tss.student_management_system.model.Student;
import com.tss.student_management_system.model.StudentManagementSystem;
import com.tss.student_management_system.model.templates.CourseTemplate;

import static com.tss.student_management_system.model.Constants.*;

public class StudentService {

    public int assignNewCourse(Student student, CourseTemplate courseTemplate){
        int studentCourseListSize = student.getStudentCourseListSize();
        int maxLimit = getMaxCoursePerStudent();

        if(studentCourseListSize == maxLimit){
            // Per Student Max Course Limit Reached
            return -1;
        }

        for(int i=0;i<studentCourseListSize;i++){
            CourseTemplate currentTemplate = student.studentCourseList[i].getTemplate();
            if(courseTemplate.getId() == currentTemplate.getId()){
                // Redundant Course Assignment Request
                return 0;
            }
        }

        student.studentCourseList[studentCourseListSize] = new Course(courseTemplate);
        student.setStudentCourseListSize(studentCourseListSize+1);

        return 1;
    }

    public boolean noCourse(Student student){
        if(student.getStudentCourseListSize() == 0){
            System.out.println(ANSI_RED + "No Course is assigned to this student yet !" + ANSI_RESET);
            return true;
        }
        return false;
    }

    public int indexOfCourse(Student student, int id){
        int studentCourseListSize = student.getStudentCourseListSize();
        for(int i=0;i<studentCourseListSize;i++){
            if(student.studentCourseList[i].getTemplate().getId() == id){
                return i;
            }
        }
        return -1;
    }

    public Course selectCourse(Student student){
        if(noCourse(student)) return null;
        int index;
        while(true){
            System.out.print("Course Id: ");
            int courseId = sc.nextInt();
            index = indexOfCourse(student, courseId);
            if(index == -1){
                System.out.println(ANSI_RED + "Enter a Valid Course Id !" + ANSI_RESET);
            }
            else{
                break;
            }
        }

        return student.studentCourseList[index];
    }

    public void display(Student student){
        System.out.println("----------------------------");
        System.out.println("Student Id: " + student.getId());
        System.out.println("Student Name: " + student.getName());
        System.out.println("Student's Courses: ");
        CourseService.displayHeading();
        double totalPendingFees = 0;
        for(int i=0;i<student.getStudentCourseListSize();i++){
            totalPendingFees += student.studentCourseList[i].getPendingFees();
            courseService.display(student.studentCourseList[i]);
        }
        System.out.print("Total Pending Fees: ");
        System.out.println(totalPendingFees);
        System.out.println("----------------------------");
    }
}
