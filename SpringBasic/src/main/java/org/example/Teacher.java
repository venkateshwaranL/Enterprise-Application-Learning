package org.example;

public class Teacher implements Roll {
    @Override
    public void showRoll() {
        System.out.println("Default Roll"+Teacher.class);
    }

    public Teacher(){
        System.out.println("Teacher Here !");
    }
    public void showTeacher(){
        System.out.println("English Teacher");
    }
}