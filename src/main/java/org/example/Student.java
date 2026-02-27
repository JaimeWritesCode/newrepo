package org.example;


public class Student {
    private String studentName;
    private int studentAge;
    private String studentCourse;

   public Student(){

    }

    public Student(String name, int age, String studentCourse){
     this.studentName = name;
     this.studentAge = age;
    }

    //getter
 public String getstudentName(){
        return studentName;
 }

    public void setstudentName(){
        this.studentName=studentName;
    }

 public int getStudentAge(){
        return studentAge;
 }

 //setter


    public void setStudentAge(){
        this.studentAge=studentAge;
    }

    public void setStudentCourse(){
       this.studentCourse=studentCourse;
    }

    public String getStudentCourse(){
       return getStudentCourse();
    }


    @Override
    public String toString() {
        return "Student name: " + studentName +
                "\nStudent age: " + studentAge;
    }
}
