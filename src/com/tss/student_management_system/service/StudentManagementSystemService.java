package com.tss.student_management_system.service;

import com.tss.student_management_system.model.Course;
import com.tss.student_management_system.model.Student;
import com.tss.student_management_system.model.StudentManagementSystem;
import com.tss.student_management_system.model.templates.CourseTemplate;

import static com.tss.student_management_system.model.Constants.*;

public class StudentManagementSystemService {

    public boolean noStudent(StudentManagementSystem currentSystem){
        if(currentSystem.getStudentListSize() == 0){
            System.out.println(ANSI_RED + "No Student is created yet !" + ANSI_RESET);
            return true;
        }
        return false;
    }

    public boolean noCourseTemplate(StudentManagementSystem currentSystem){
        if(currentSystem.getCourseTemplateListSize() == 0){
            System.out.println(ANSI_RED + "No Course Template is created yet !" + ANSI_RESET);
            return true;
        }
        return false;
    }

    public int indexOfStudent(StudentManagementSystem currentSystem, int id){
        int studentListSize = currentSystem.getStudentListSize();
        for(int i=0;i<studentListSize;i++){
            if(currentSystem.studentList[i].getId() == id){
                return i;
            }
        }
        return -1;
    }

    public Student selectStudent(StudentManagementSystem currentSystem){
        if(noStudent(currentSystem)) return null;
        int index;
        while(true) {
            System.out.print("Student Id: ");
            int id = sc.nextInt();
            index = this.indexOfStudent(currentSystem, id);
            if(index == -1){
                System.out.println(ANSI_RED + "Enter a Valid Id !" + ANSI_RESET);
            }
            else break;
        }

        return currentSystem.studentList[index];
    }

    public int indexOfCourseTemplate(StudentManagementSystem currentSystem, int id){
        int courseTemplateListSize = currentSystem.getCourseTemplateListSize();
        for(int i=0;i<courseTemplateListSize;i++){
            if(currentSystem.courseTemplateList[i].getId() == id){
                return i;
            }
        }
        return -1;
    }

    public CourseTemplate selectCourseTemplate(StudentManagementSystem currentSystem){
        if(noCourseTemplate(currentSystem)) return null;
        int index;
        while(true){
            System.out.print("Course Id: ");
            int courseId = sc.nextInt();
            index = indexOfCourseTemplate(currentSystem, courseId);
            if(index == -1){
                System.out.println(ANSI_RED + "Enter a Valid Course Id !" + ANSI_RESET);
            }
            else{
                break;
            }
        }

        return currentSystem.courseTemplateList[index];
    }

    public void assignNewCourse(StudentManagementSystem currentSystem){
        Student student = selectStudent(currentSystem);
        CourseTemplate courseTemplate = selectCourseTemplate(currentSystem);

        if(courseTemplate == null || student == null) return;

        int result = studentService.assignNewCourse(student, courseTemplate);

        if(result == -1){
            System.out.println(ANSI_RED + "Per Student Max Limit Reached !" + ANSI_RESET);
        }
        else if(result == 0){
            System.out.println(ANSI_RED + "Student is Already Registered with this course !" + ANSI_RESET);
        }
        else{
            System.out.println(ANSI_GREEN + "Course Assigned !" + ANSI_RESET);
        }
    }

    public void addNewStudent(StudentManagementSystem currentSystem){
        int studentListSize = currentSystem.getStudentListSize();
        if(studentListSize == getMaxStudent()){
            System.out.println(ANSI_RED + "Max Students Limit Reached !\n" + ANSI_RESET);
            return;
        }

        System.out.print("Enter Name of Student: ");
        sc.nextLine();
        String newStudentName = sc.nextLine();

        currentSystem.studentList[studentListSize] = new Student(newStudentName);
        currentSystem.setStudentListSize(studentListSize+1);
        System.out.println(ANSI_GREEN + "New Student Recorded With Id " + currentSystem.studentList[studentListSize].getId() + " !" + ANSI_RESET);
    }

    public void addNewCourseTemplate(StudentManagementSystem currentSystem){
        int courseTemplateListSize = currentSystem.getCourseTemplateListSize();
        if(courseTemplateListSize == getMaxCourseTemplate()){
            System.out.println(ANSI_RED + "Max Course Limit Reached !\n" + ANSI_RESET);
            return;
        }

        System.out.print("Enter Name of Course: ");
        sc.nextLine();
        String newCourseTemplateName = sc.nextLine();

        System.out.print("Enter Course Duration (in Months) :");
        double durationInMonths = sc.nextInt();

        System.out.print("Enter Course Fee: ");
        double courseFee = sc.nextDouble();

        currentSystem.courseTemplateList[courseTemplateListSize] = new CourseTemplate(durationInMonths, newCourseTemplateName, courseFee);
        currentSystem.setCourseTemplateListSize(courseTemplateListSize+1);

        System.out.println(ANSI_GREEN + "Course Added !" + ANSI_RESET);
    }

    public void payFees(StudentManagementSystem currentSystem){
        Student student = selectStudent(currentSystem);

        if(student == null) return;

        Course course = studentService.selectCourse(student);

        if(course == null) return;

        double amount;
        while(true){
            System.out.print("Enter Amount being Paid: ");
            amount = sc.nextDouble();

            if(!courseService.payFees(course, amount)){
                System.out.println(ANSI_RED + "Enter Valid Amount !" + ANSI_RESET);
            }
            else break;
        }

        System.out.println(ANSI_GREEN + "Fees Paid !" + ANSI_RESET);
    }

    public void viewPendingFees(StudentManagementSystem currentSystem){
        Student student = selectStudent(currentSystem);

        if(student == null) return;

        Course course = studentService.selectCourse(student);

        if(course == null) return;

        System.out.println(ANSI_GREEN + "Pending Fees For Selected Course: " + course.getPendingFees() + ANSI_RESET);
    }

    public void displayCourseTemplate(StudentManagementSystem currentSystem){
        CourseTemplate courseTemplate = selectCourseTemplate(currentSystem);

        if(courseTemplate == null) return;

        System.out.printf("%-5s %-15s %-20s %-10s%n", "id", "Name", "Duration", "Fee");
        System.out.printf("%-5d %-15s %-20s %-10s%n", courseTemplate.getId(), courseTemplate.getName(), (courseTemplate.getDurationInMonths()) + " Months.", courseTemplate.getFee());
    }

    public void displayAllCoursesTemplates(StudentManagementSystem currentSystem){
        if(noCourseTemplate(currentSystem)) return;

        System.out.printf("%-5s %-15s %-20s %-10s%n", "id", "Name", "Duration", "Fee");
        for(int i=0;i<currentSystem.getCourseTemplateListSize();i++) {
            System.out.printf("%-5d %-15s %-20s %-10s%n", currentSystem.courseTemplateList[i].getId(), currentSystem.courseTemplateList[i].getName(), (currentSystem.courseTemplateList[i].getDurationInMonths()) + " Months.", currentSystem.courseTemplateList[i].getFee());
        }
    }

    public void displayStudent(StudentManagementSystem currentSystem){
        Student student = selectStudent(currentSystem);

        if(student == null) return;

        studentService.display(student);
    }

    public void displayAllStudent(StudentManagementSystem currentSystem){
        if(noStudent(currentSystem)) return;

        for(int i=0;i<currentSystem.getStudentListSize();i++){
            studentService.display(currentSystem.studentList[i]);
        }
    }

    public void start(StudentManagementSystem currentSystem){
        while(true){
            System.out.print(ANSI_BLUE + """
                    Menu\
                    
                    1. Add New Student\
                    
                    2. Pay Fees\
                    
                    3. View Pending Fees\
                    
                    4. Display a student\
                    
                    5. Display All Students\
                    
                    6. Create New Course\
                    
                    7. Assign New Course to Student\
                    
                    8. Display a Course\
                    
                    9. Display All Courses\
                    
                    0. Back\
                    
                    Enter your choice:\s""" + ANSI_RESET);

            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    addNewStudent(currentSystem);
                    break;
                case 2:
                    payFees(currentSystem);
                    break;
                case 3:
                    viewPendingFees(currentSystem);
                    break;
                case 4:
                    displayStudent(currentSystem);
                    break;
                case 5:
                    displayAllStudent(currentSystem);
                    break;
                case 6:
                    addNewCourseTemplate(currentSystem);
                    break;
                case 7:
                    assignNewCourse(currentSystem);
                    break;
                case 8:
                    displayCourseTemplate(currentSystem);
                    break;
                case 9:
                    displayAllCoursesTemplates(currentSystem);
                    break;
                case 0:
                    return;
                default:
                    System.out.println(ANSI_RED + "Invalid Choice !\n" + ANSI_RESET);
            }
        }
    }
}
