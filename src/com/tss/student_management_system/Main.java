package com.tss.student_management_system;

import com.tss.student_management_system.model.StudentManagementSystem;

import java.io.PrintStream;

import static com.tss.student_management_system.model.Constants.sc;
import static com.tss.student_management_system.model.Constants.studentManagementSystemService;

public class Main {
    public static void main(String[] args) {

        StudentManagementSystem[] organizations = new StudentManagementSystem[5];
        organizations[0] = new StudentManagementSystem("Default");
        organizations[1] = new StudentManagementSystem("School A");
        organizations[2] = new StudentManagementSystem("Tution B");
        organizations[3] = new StudentManagementSystem("Coaching C");
        organizations[4] = new StudentManagementSystem("School K");

        int chosenOrganization = 0;

        while(true) {
            studentManagementSystemService.start(organizations[chosenOrganization]);

            System.out.println("\nStudent Management Systems:");
            for(int i=0;i<5;i++){
                System.out.println(i + ". " + organizations[i].systemName);
            }
            System.out.println("Any other number to exit !");

            System.out.print("Enter: ");
            chosenOrganization = sc.nextInt();
            if(chosenOrganization < 0 || chosenOrganization >= 5){
                break;
            }
        }
        System.out.println("Exiting ...");
    }
}