package org.example;
import service.StudentEnrollment;

public class Main {
    public static void main(String[] args) {
       StudentEnrollment enrollment = new StudentEnrollment();

       StudentEnrollment.addStudent(new Student("Student", 17,"Information Technology"));

      enrollment.displayall();
    }
}