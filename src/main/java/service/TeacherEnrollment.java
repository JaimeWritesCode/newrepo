package service;
import org.example.Teacher;

import java.util.ArrayList;

public class TeacherEnrollment {
    private static ArrayList<Teacher> teachers = new ArrayList();

    //create
    public static void addTeacher(Teacher teacher){
        teachers.add(teacher);
    }

    //read
    public void displayall(){
        System.out.println(teachers);
    }
}
