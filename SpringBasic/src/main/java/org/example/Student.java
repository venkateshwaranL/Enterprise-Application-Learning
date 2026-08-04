package org.example;

public class Student implements Roll {
    @Override
    public void showRoll() {
        System.out.println("Default Roll"+Student.class);
    }

    public Student(){
        System.out.println("Hi I'm Student");
    }
    public void show(){
        System.out.println("Mass Student");
    }
}
