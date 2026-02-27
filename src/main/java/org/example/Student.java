package org.example;
import java.util.ArrayList;

public class Student {
    private ArrayList<Student> studentArrayList = new ArrayList<>();
    private String name;
    private int age;

    Student(String name, int age){
     this.name = name;
     this.age = age;
    }

    @Override
    public String toString() {
        return "Student name: " + name +
                "\nStudent age: " + age;
    }
}
