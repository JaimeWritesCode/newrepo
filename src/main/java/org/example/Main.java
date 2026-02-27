package org.example;
import service.StudentEnrollment;
import service.TeacherEnrollment;

public class Main {
    public static void main(String[] args) {
       StudentEnrollment enrollment = new StudentEnrollment();

       StudentEnrollment.addStudent(new Student("Student", 17,"Information Technology"));

      enrollment.displayall();

      TeacherEnrollment teacherEnrollment = new TeacherEnrollment();

      TeacherEnrollment.addTeacher(new Teacher("Ronald", 25, "CITE"));

      teacherEnrollment.displayall();
    }
}