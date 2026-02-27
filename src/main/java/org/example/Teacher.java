package org.example;

public class Teacher {
    private String teacherName;
    private int teacherAge;
    private String teacherDepartment;

    public Teacher(){

    }

    public String getTeacherName(){
        return teacherName;
    }

    public void setTeacherName(){
        this.teacherName=teacherName;
    }

    public int getTeacherAge(){
        return teacherAge;
    }

    public int setTeacherAge(){
        this.teacherAge=teacherAge;
        return 0;
    }

    public Teacher(String teacherName, int teacherAge, String teacherDepartment){
        this.teacherName=teacherName;
        this.teacherAge=teacherAge;
        this.teacherDepartment=teacherDepartment;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "teacherName='" + teacherName + '\'' +
                ", teacherAge=" + teacherAge +
                ", teacherDepartment='" + teacherDepartment + '\'' +
                '}';
    }
}

