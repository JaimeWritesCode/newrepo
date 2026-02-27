package service;

import org.example.Student;

import java.util.ArrayList;

public class StudentEnrollment {
    private static ArrayList<Student> studentArrayList = new ArrayList<>();

    //create
    public static void addStudent(Student student){
        studentArrayList.add(student);
    }

    //read
    public void displayall(){
        System.out.println(studentArrayList);
    }

}
